package in.trueid.hr.notification.event;

import java.time.LocalDate;

public record AttendanceMarkedEvent(
        Long attendanceId,
        Long employeeId,
        LocalDate attendanceDate,
        String status
) {}