package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.audit.Auditable;
import in.trueid.employeeapi.employeeapi.dto.AttendanceRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Attendance;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.repository.AttendanceRepository;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AttendanceServiceImpl implements AttendanceService{
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository,
                                 EmployeeRepository employeeRepository){
        this.attendanceRepository=attendanceRepository;
        this.employeeRepository=employeeRepository;
    }

    @CacheEvict(value = "attendance", key = "#empId")
    @Override
    @Transactional
    @Auditable(action = "MARK_ATTENDANCE", entity = "Attendance")
    public AttendanceResponseDTO markAttendance(Integer empId, AttendanceRequestDTO requestDTO) {
        Employee employee = employeeRepository.findById(empId).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with Id: " + empId));
        String normalizedStatus = requestDTO.status().trim().toUpperCase();
        Attendance attendance = new Attendance(requestDTO.attendanceDate(), normalizedStatus, employee);
        Attendance saved = attendanceRepository.save(attendance);
        return toResponseDTO(saved);
    }

    @Cacheable(value = "attendance", key = "#empId")
    @Override
    public List<AttendanceResponseDTO> getAttendanceByEmployee(Integer empId) {
        if (!employeeRepository.existsById(empId)) {
            throw new EmployeeNotFoundException("Employee not found with id: " + empId);
        }
        return attendanceRepository.findByEmployee_EmpIdOrderByAttendanceDateDesc(empId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private AttendanceResponseDTO toResponseDTO(Attendance attendance) {
        Employee emp = attendance.getEmployee();
        return new AttendanceResponseDTO(
                attendance.getAttendanceId(),
                emp.getEmpId(),
                emp.getName(),
                attendance.getAttendanceDate(),
                attendance.getStatus()
        );
    }

}
