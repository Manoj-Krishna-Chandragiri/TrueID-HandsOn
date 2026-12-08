package in.trueid.employeeapi.employeeapi.notification;

import in.trueid.employeeapi.employeeapi.entity.LeaveStatus;

import java.time.LocalDate;

public record LeaveStatusChangedEvent(
        Integer leaveId,
        Integer employeeId,
        String employeeName,
        String employeeEmail,
        LocalDate startDate,
        LocalDate endDate,
        LeaveStatus status
) {
}
