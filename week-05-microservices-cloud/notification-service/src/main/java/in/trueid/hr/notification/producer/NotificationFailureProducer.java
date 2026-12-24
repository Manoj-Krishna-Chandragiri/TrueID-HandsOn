package in.trueid.hr.notification.producer;

import in.trueid.hr.notification.event.NotificationFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationFailureProducer {

    public static final String TOPIC = "attendance.notification.failed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishFailure(Long attendanceId, Long employeeId, String reason) {
        NotificationFailedEvent event = new NotificationFailedEvent(
                attendanceId,
                employeeId,
                reason,
                Instant.now()
        );

        String key = employeeId != null ? String.valueOf(employeeId) : "UNKNOWN";

        kafkaTemplate.send(TOPIC, key, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error(
                                "Failed to publish NotificationFailedEvent for attendanceId={} employeeId={}: {}",
                                attendanceId,
                                employeeId,
                                ex.getMessage()
                        );
                    } else if (result != null) {
                        log.warn(
                                "Published NotificationFailedEvent to topic={} partition={} offset={} attendanceId={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset(),
                                attendanceId
                        );
                    }
                });
    }
}