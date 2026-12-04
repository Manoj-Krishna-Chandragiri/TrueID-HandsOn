package in.trueid.employeeapi.employeeapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LeaveApplyRequestDTO(
        @NotNull(message = "Start Date is required")
        LocalDate startDate,
        @NotNull(message = "End Date is required")
        LocalDate endDate,
        @NotBlank(message = "reason is required")
        String reason
){}
