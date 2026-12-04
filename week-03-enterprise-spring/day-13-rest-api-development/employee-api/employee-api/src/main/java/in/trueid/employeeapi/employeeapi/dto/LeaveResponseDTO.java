package in.trueid.employeeapi.employeeapi.dto;


import java.time.LocalDate;

public record LeaveResponseDTO(
        Integer leaveId,
        Integer empId,
        String employeeName,
        LocalDate startDate,
        LocalDate endDate,
        String reason,
        String status
) {}
