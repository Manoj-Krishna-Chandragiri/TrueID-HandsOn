package in.trueid.hr.attendance.event;

import java.time.LocalDate;

public record AttendanceMarkedEvent(
        Long attendanceId,
        Long employeeId,
        LocalDate attendanceDate,
        String status
) {}