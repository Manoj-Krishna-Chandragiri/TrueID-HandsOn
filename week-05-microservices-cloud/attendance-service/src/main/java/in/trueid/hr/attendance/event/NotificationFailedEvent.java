package in.trueid.hr.attendance.event;

import java.time.Instant;

public record NotificationFailedEvent(
        Long attendanceId,
        Long employeeId,
        String reason,
        Instant failedAt
) {
}