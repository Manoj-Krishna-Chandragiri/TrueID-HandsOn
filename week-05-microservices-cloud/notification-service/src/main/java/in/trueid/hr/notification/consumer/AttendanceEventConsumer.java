package in.trueid.hr.notification.consumer;

import in.trueid.hr.notification.dto.NotificationRequest;
import in.trueid.hr.notification.event.AttendanceMarkedEvent;
import in.trueid.hr.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttendanceEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "attendance.marked", groupId = "${spring.kafka.consumer.group-id}")
    public void onAttendanceMarked(AttendanceMarkedEvent event) {
        if (event == null) {
            log.warn("Received null AttendanceMarkedEvent, skipping");
            return;
        }

        log.info(
                "Received AttendanceMarkedEvent attendanceId={} employeeId={} date={} status={}",
                event.attendanceId(),
                event.employeeId(),
                event.attendanceDate(),
                event.status()
        );

        NotificationRequest request = NotificationRequest.builder()
                .employeeId(event.employeeId())
                .recipient("PENDING")
                .subject("Attendance Marked")
                .message("Attendance recorded as " + event.status() + " on " + event.attendanceDate())
                .channel("EMAIL")
                .build();

        notificationService.sendNotification(request);
    }
}
