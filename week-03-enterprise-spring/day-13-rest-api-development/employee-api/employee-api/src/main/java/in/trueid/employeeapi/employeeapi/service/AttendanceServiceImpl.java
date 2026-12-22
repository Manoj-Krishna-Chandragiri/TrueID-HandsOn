package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.audit.Auditable;
import in.trueid.employeeapi.employeeapi.dto.AttendanceRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Attendance;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.repository.AttendanceRepository;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import org.redisson.api.RLocalCachedMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// Previous Caffeine/Spring @CacheEvict & @Cacheable imports:
// import org.springframework.cache.annotation.CacheEvict;
// import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class AttendanceServiceImpl implements AttendanceService {

    private static final Logger log=LoggerFactory.getLogger(AttendanceServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final Optional<RLocalCachedMap<Integer, List<AttendanceResponseDTO>>> attendanceCache;

    public AttendanceServiceImpl(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository,
            Optional<RLocalCachedMap<Integer, List<AttendanceResponseDTO>>> attendanceCache
    ) {
        this.attendanceRepository=attendanceRepository;
        this.employeeRepository=employeeRepository;
        this.attendanceCache=attendanceCache;
    }

    // @CacheEvict(value = "attendance", key = "#empId")
    @Override
    @Transactional
    @Auditable(action = "MARK_ATTENDANCE", entity = "Attendance")
    public AttendanceResponseDTO markAttendance(Integer empId, AttendanceRequestDTO requestDTO) {
        Employee employee=employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with Id: "+empId));
        String normalizedStatus=requestDTO.status().trim().toUpperCase();
        Attendance attendance=new Attendance(requestDTO.attendanceDate(), normalizedStatus, employee);
        Attendance saved=attendanceRepository.save(attendance);
        attendanceCache.ifPresent(map -> {
            map.fastRemove(empId);
            log.info("[REDISSON-LOCAL EVICT] attendanceLocalCache key={}", empId);
        });
        return toResponseDTO(saved);
    }

    // @Cacheable(value = "attendance", key = "#empId")
    @Override
    public List<AttendanceResponseDTO> getAttendanceByEmployee(Integer empId) {
        if (attendanceCache.isPresent()) {
            List<AttendanceResponseDTO> cached=attendanceCache.get().get(empId);
            if (cached != null) {
                log.info("[REDISSON-LOCAL HIT] attendanceLocalCache key={}", empId);
                return cached;
            }
            log.info("[REDISSON-LOCAL MISS] attendanceLocalCache key={}", empId);
        }

        if (!employeeRepository.existsById(empId)) {
            throw new EmployeeNotFoundException("Employee not found with id: "+empId);
        }
        List<AttendanceResponseDTO> result=attendanceRepository.findByEmployee_EmpIdOrderByAttendanceDateDesc(empId)
                .stream()
                .map(this::toResponseDTO)
                .toList();

        attendanceCache.ifPresent(map -> {
            map.fastPut(empId, result);
            log.info("[REDISSON-LOCAL PUT] attendanceLocalCache key={} size={}", empId, result.size());
        });
        return result;
    }

    private AttendanceResponseDTO toResponseDTO(Attendance attendance) {
        Employee emp=attendance.getEmployee();
        return new AttendanceResponseDTO(
                attendance.getAttendanceId(),
                emp.getEmpId(),
                emp.getName(),
                attendance.getAttendanceDate(),
                attendance.getStatus()
        );
    }
}