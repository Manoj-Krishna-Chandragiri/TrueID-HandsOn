package in.trueid.hr.attendance.producer;

import in.trueid.hr.attendance.event.AttendanceMarkedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttendanceEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishAttendanceMarked(AttendanceMarkedEvent event) {
        String key = String.valueOf(event.employeeId());

        kafkaTemplate.send("attendance.marked", key, event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish AttendanceMarkedEvent for employeeId={}",
                                event.employeeId(), ex);
                    } else if (result != null) {
                        log.info("Published AttendanceMarkedEvent to topic={} partition={} offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
