
package in.trueid.hr.attendance.service;

import in.trueid.hr.attendance.client.EmployeeClient;
import in.trueid.hr.attendance.dto.AttendanceRequest;
import in.trueid.hr.attendance.dto.EmployeeResponse;
import in.trueid.hr.attendance.entity.Attendance;
import in.trueid.hr.attendance.event.AttendanceMarkedEvent;
import in.trueid.hr.attendance.outbox.OutboxEvent;
import in.trueid.hr.attendance.outbox.OutboxEventRepository;
import in.trueid.hr.attendance.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeClient employeeClient;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    public Attendance markAttendance(AttendanceRequest request) {

        EmployeeResponse employee =
                employeeClient.getEmployeeById(request.getEmployeeId());

        if ("INACTIVE".equalsIgnoreCase(employee.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot mark attendance for inactive employee with id: "
                            + request.getEmployeeId()
            );
        }

        if (attendanceRepository.existsByEmployeeIdAndAttendanceDate(
                request.getEmployeeId(),
                request.getAttendanceDate()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Attendance already recorded for employee "
                            + request.getEmployeeId()
                            + " on date " + request.getAttendanceDate()
            );
        }

        String resolvedStatus =
                (request.getStatus() == null || request.getStatus().isBlank())
                        ? "PRESENT"
                        : request.getStatus();

        Attendance attendance = Attendance.builder()
                .employeeId(request.getEmployeeId())
                .attendanceDate(request.getAttendanceDate())
                .checkInTime(request.getCheckInTime())
                .checkOutTime(request.getCheckOutTime())
                .status(resolvedStatus)
                .build();

        Attendance saved = attendanceRepository.save(attendance);

        // Save attendance event to Outbox table
        AttendanceMarkedEvent event = new AttendanceMarkedEvent(
                saved.getId(),
                saved.getEmployeeId(),
                saved.getAttendanceDate(),
                saved.getStatus()
        );

        outboxEventRepository.save(OutboxEvent.builder()
                .aggregateType("ATTENDANCE")
                .aggregateId(String.valueOf(saved.getId()))
                .eventType("AttendanceMarkedEvent")
                .topic("attendance.marked")
                .partitionKey(String.valueOf(saved.getEmployeeId()))
                .payload(writeJson(event))
                .status("PENDING")
                .build());

        return saved;
    }

    @Transactional(readOnly = true)
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Attendance record not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<Attendance> getAttendanceByEmployeeId(Long employeeId) {
        employeeClient.getEmployeeById(employeeId);
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    @Transactional(readOnly = true)
    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByAttendanceDate(date);
    }

    public Attendance updateAttendance(Long id, AttendanceRequest request) {
        Attendance existing = getAttendanceById(id);
        employeeClient.getEmployeeById(request.getEmployeeId());

        boolean keyChanged =
                !existing.getEmployeeId().equals(request.getEmployeeId())
                        || !existing.getAttendanceDate().equals(request.getAttendanceDate());

        if (keyChanged && attendanceRepository.existsByEmployeeIdAndAttendanceDate(
                request.getEmployeeId(),
                request.getAttendanceDate()
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Attendance already recorded for employee "
                            + request.getEmployeeId()
                            + " on date " + request.getAttendanceDate()
            );
        }

        existing.setEmployeeId(request.getEmployeeId());
        existing.setAttendanceDate(request.getAttendanceDate());
        existing.setCheckInTime(request.getCheckInTime());
        existing.setCheckOutTime(request.getCheckOutTime());

        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            existing.setStatus(request.getStatus());
        }

        return attendanceRepository.save(existing);
    }

    private String writeJson(Object event) {
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Failed to serialize event payload", e
            );
        }
    }

    public void deleteAttendance(Long id) {
        Attendance existing = getAttendanceById(id);
        attendanceRepository.delete(existing);
    }
}
