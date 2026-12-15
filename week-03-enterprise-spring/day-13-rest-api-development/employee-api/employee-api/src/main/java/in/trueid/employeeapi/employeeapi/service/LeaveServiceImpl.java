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
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final ApplicationEventPublisher eventPublisher;

    public LeaveServiceImpl(
            LeaveRequestRepository leaveRequestRepository,
            EmployeeRepository employeeRepository,
            ApplicationEventPublisher eventPublisher
    ) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
        this.eventPublisher=eventPublisher;
    }

    @CacheEvict(value = "leaves", allEntries=true)
    @Override
    @Transactional
    @Auditable(action = "APPLY_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO applyLeave(Integer empId, LeaveApplyRequestDTO requestDTO) {
        if (requestDTO.endDate().isBefore(requestDTO.startDate())) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        LeaveRequest request = new LeaveRequest(
                employee,
                requestDTO.startDate(),
                requestDTO.endDate(),
                requestDTO.reason().trim(),
                LeaveStatus.PENDING
        );
        return toResponseDTO(leaveRequestRepository.save(request));
    }

    @CacheEvict(value = "leaves", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "APPROVE_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO approveLeave(Integer leaveId) {
        LeaveRequest request = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new EmployeeNotFoundException("Leave request not found with id: " + leaveId));
        request.setStatus(LeaveStatus.APPROVED);
        Employee emp = request.getEmployee();
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(
                request.getLeaveId(),
                emp.getEmpId(),
                emp.getName(),
                emp.getEmail(),
                request.getStartDate(),
                request.getEndDate(),
                request.getStatus()
        ));

        return toResponseDTO(request);
    }

    @CacheEvict(value = "leaves", allEntries = true)
    @Override
    @Transactional
    @Auditable(action = "REJECT_LEAVE", entity = "LeaveRequest")
    public LeaveResponseDTO rejectLeave(Integer leaveId) {
        LeaveRequest request = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new EmployeeNotFoundException("Leave request not found with id: " + leaveId));
        request.setStatus(LeaveStatus.REJECTED);
        Employee emp = request.getEmployee();
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(
                request.getLeaveId(),
                emp.getEmpId(),
                emp.getName(),
                emp.getEmail(),
                request.getStartDate(),
                request.getEndDate(),
                request.getStatus()
        ));
        return toResponseDTO(request);
    }

    @Cacheable(value = "leaves", key = "'emp:' + #empId")
    @Override
    public List<LeaveResponseDTO> getLeavesByEmployee(Integer empId) {
        if (!employeeRepository.existsById(empId)) {
            throw new EmployeeNotFoundException("Employee not found with id: " + empId);
        }
        return leaveRequestRepository.findByEmployee_EmpIdOrderByStartDateDesc(empId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Cacheable(value = "leaves", key = "'status:' + #status.trim().toUpperCase()")
    @Override
    public List<LeaveResponseDTO> getLeavesByStatus(String status) {
        String normalized = status.trim().toUpperCase();
        return leaveRequestRepository.findByStatusOrderByStartDateAsc(LeaveStatus.valueOf(normalized))
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private LeaveResponseDTO toResponseDTO(LeaveRequest leave) {
        Employee emp = leave.getEmployee();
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