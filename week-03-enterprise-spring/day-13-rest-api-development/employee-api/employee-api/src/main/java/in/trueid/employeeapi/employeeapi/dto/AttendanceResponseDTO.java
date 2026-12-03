package in.trueid.employeeapi.employeeapi.dto;

import org.apache.logging.log4j.message.StringFormattedMessage;

import java.time.LocalDate;

public record AttendanceResponseDTO(
        Integer attendanceId,
        Integer empId,
        String employeeName,
        LocalDate attendanceDate,
        String status
) {}