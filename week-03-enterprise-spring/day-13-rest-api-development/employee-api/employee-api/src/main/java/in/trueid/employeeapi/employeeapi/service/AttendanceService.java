package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.AttendanceRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import java.util.List;

public interface AttendanceService {
    AttendanceResponseDTO markAttendance(Integer empId, AttendanceRequestDTO requestDTO);
    List<AttendanceResponseDTO> getAttendanceByEmployee(Integer empId);
}
