package in.trueid.employeeapi.employeeapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AttendanceRequestDTO(
        @NotNull(message = "Attendance date is required")
        LocalDate attendanceDate,
        @NotBlank(message = "Status is required")
        String status
) {}
