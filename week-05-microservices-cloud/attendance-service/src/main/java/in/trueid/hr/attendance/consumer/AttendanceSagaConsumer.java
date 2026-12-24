package in.trueid.hr.attendance.consumer;

import in.trueid.hr.attendance.entity.Attendance;
import in.trueid.hr.attendance.event.NotificationFailedEvent;
import in.trueid.hr.attendance.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttendanceSagaConsumer {

    private final AttendanceRepository attendanceRepository;

    @KafkaListener(
            topics = "attendance.notification.failed",
            groupId = "${spring.kafka.consumer.group-id:attendance-service-group}"
    )
    @Transactional
    public void onNotificationFailed(NotificationFailedEvent event) {
        attendanceRepository.findById(event.attendanceId()).ifPresentOrElse(
                attendance -> {
                    if ("NOTIFICATION_FAILED".equalsIgnoreCase(attendance.getStatus())) {
                        log.info("Saga compensation already applied for attendanceId={}", event.attendanceId());
                        return;
                    }
                    attendance.setStatus("NOTIFICATION_FAILED");
                    attendanceRepository.save(attendance);
                    log.warn(
                            "Saga compensated attendanceId={} employeeId={} reason={}",
                            event.attendanceId(),
                            event.employeeId(),
                            event.reason()
                    );
                },
                () -> log.warn(
                        "Saga compensation skipped: attendanceId={} not found",
                        event.attendanceId()
                )
        );
    }
}