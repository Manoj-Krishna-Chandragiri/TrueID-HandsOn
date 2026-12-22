package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.audit.Auditable;
import in.trueid.employeeapi.employeeapi.dto.LeaveApplyRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.LeaveResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.entity.LeaveRequest;
import in.trueid.employeeapi.employeeapi.entity.LeaveStatus;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.notification.LeaveStatusChangedEvent;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import in.trueid.employeeapi.employeeapi.repository.LeaveRequestRepository;
import org.redisson.api.RLocalCachedMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// Previous Caffeine/Spring @CacheEvict & @Cacheable imports:
// import org.springframework.cache.annotation.CacheEvict;
// import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class LeaveServiceImpl implements LeaveService {

    private static final Logger log=LoggerFactory.getLogger(LeaveServiceImpl.class);

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final Optional<RLocalCachedMap<String, List<LeaveResponseDTO>>> leavesCache;

    public LeaveServiceImpl(
            LeaveRequestRepository leaveRequestRepository,
            EmployeeRepository employeeRepository,
            ApplicationEventPublisher eventPublisher,
            Optional<RLocalCachedMap<String, List<LeaveResponseDTO>>> leavesCache
    ) {
        this.leaveRequestRepository=leaveRequestRepository;
        this.employeeRepository=employeeRepository;
        this.eventPublisher=eventPublisher;
        this.leavesCache=leavesCache;
    }

    // @CacheEvict(value = "leaves", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "APPLY_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO applyLeave(Integer empId, LeaveApplyRequestDTO requestDTO) {
        if (requestDTO.endDate().isBefore(requestDTO.startDate())) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        Employee employee=employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+empId));

        LeaveRequest request=new LeaveRequest(
                employee,
                requestDTO.startDate(),
                requestDTO.endDate(),
                requestDTO.reason().trim(),
                LeaveStatus.PENDING
        );
        LeaveResponseDTO savedDto=toResponseDTO(leaveRequestRepository.save(request));
        leavesCache.ifPresent(map -> {
            map.clear();
            log.info("[REDISSON-LOCAL CLEAR] leavesLocalCache after APPLY_LEAVE empId={}", empId);
        });
        return savedDto;
    }

    // @CacheEvict(value = "leaves", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "APPROVE_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO approveLeave(Integer leaveId) {
        LeaveRequest request=leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new EmployeeNotFoundException("Leave request not found with id: "+leaveId));
        request.setStatus(LeaveStatus.APPROVED);
        Employee emp=request.getEmployee();
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(
                request.getLeaveId(),
                emp.getEmpId(),
                emp.getName(),
                emp.getEmail(),
                request.getStartDate(),
                request.getEndDate(),
                request.getStatus()
        ));
        leavesCache.ifPresent(map -> {
            map.clear();
            log.info("[REDISSON-LOCAL CLEAR] leavesLocalCache after APPROVE_LEAVE leaveId={}", leaveId);
        });
        return toResponseDTO(request);
    }

    // @CacheEvict(value = "leaves", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "REJECT_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO rejectLeave(Integer leaveId) {
        LeaveRequest request=leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new EmployeeNotFoundException("Leave request not found with id: "+leaveId));
        request.setStatus(LeaveStatus.REJECTED);
        Employee emp=request.getEmployee();
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(
                request.getLeaveId(),
                emp.getEmpId(),
                emp.getName(),
                emp.getEmail(),
                request.getStartDate(),
                request.getEndDate(),
                request.getStatus()
        ));
        leavesCache.ifPresent(map -> {
            map.clear();
            log.info("[REDISSON-LOCAL CLEAR] leavesLocalCache after REJECT_LEAVE leaveId={}", leaveId);
        });
        return toResponseDTO(request);
    }

    // @Cacheable(value = "leaves", key = "'emp:' + #empId")
    @Override
    public List<LeaveResponseDTO> getLeavesByEmployee(Integer empId) {
        String cacheKey="emp:"+empId;
        if (leavesCache.isPresent()) {
            List<LeaveResponseDTO> cached=leavesCache.get().get(cacheKey);
            if (cached != null) {
                log.info("[REDISSON-LOCAL HIT] leavesLocalCache key={}", cacheKey);
                return cached;
            }
            log.info("[REDISSON-LOCAL MISS] leavesLocalCache key={}", cacheKey);
        }

        if (!employeeRepository.existsById(empId)) {
            throw new EmployeeNotFoundException("Employee not found with id: "+empId);
        }
        List<LeaveResponseDTO> result=leaveRequestRepository.findByEmployee_EmpIdOrderByStartDateDesc(empId)
                .stream()
                .map(this::toResponseDTO)
                .toList();

        leavesCache.ifPresent(map -> {
            map.fastPut(cacheKey, result);
            log.info("[REDISSON-LOCAL PUT] leavesLocalCache key={} size={}", cacheKey, result.size());
        });
        return result;
    }

    // @Cacheable(value = "leaves", key = "'status:' + #status.trim().toUpperCase()")
    @Override
    public List<LeaveResponseDTO> getLeavesByStatus(String status) {
        String normalized=status.trim().toUpperCase();
        String cacheKey="status:"+normalized;
        if (leavesCache.isPresent()) {
            List<LeaveResponseDTO> cached=leavesCache.get().get(cacheKey);
            if (cached != null) {
                log.info("[REDISSON-LOCAL HIT] leavesLocalCache key={}", cacheKey);
                return cached;
            }
            log.info("[REDISSON-LOCAL MISS] leavesLocalCache key={}", cacheKey);
        }

        List<LeaveResponseDTO> result=leaveRequestRepository.findByStatusOrderByStartDateAsc(LeaveStatus.valueOf(normalized))
                .stream()
                .map(this::toResponseDTO)
                .toList();

        leavesCache.ifPresent(map -> {
            map.fastPut(cacheKey, result);
            log.info("[REDISSON-LOCAL PUT] leavesLocalCache key={} size={}", cacheKey, result.size());
        });
        return result;
    }

    private LeaveResponseDTO toResponseDTO(LeaveRequest leave) {
        Employee emp=leave.getEmployee();
        return new LeaveResponseDTO(
                leave.getLeaveId(),
                emp.getEmpId(),
                emp.getName(),
                leave.getStartDate(),
                leave.getEndDate(),
                leave.getReason(),
                leave.getStatus().toString()
        );
    }
}