package  com.trueid.training.spring.jpa.dto;

import  com.trueid.training.spring.jpa.entity.AttendanceStatus;
import java.time.LocalDate;
import java.time.LocalTime;

public record MarkAttendanceRequest(
        Long employeeId,
        LocalDate date,
        LocalTime checkIn,
        LocalTime checkOut,
        AttendanceStatus status
) {}
