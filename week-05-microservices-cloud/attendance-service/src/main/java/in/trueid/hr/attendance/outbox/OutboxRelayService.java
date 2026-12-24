package in.trueid.hr.attendance.outbox;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class OutboxRelayService {

    private static final int MAX_RETRIES = 5;

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, String> rawStringKafkaTemplate;

    public OutboxRelayService(
            OutboxEventRepository outboxEventRepository,
            @Value("${spring.kafka.bootstrap-servers:localhost:9092}") String bootstrapServers
    ) {
        this.outboxEventRepository = outboxEventRepository;
        this.rawStringKafkaTemplate = createRawStringKafkaTemplate(bootstrapServers);
    }

    private KafkaTemplate<String, String> createRawStringKafkaTemplate(String bootstrapServers) {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        return new KafkaTemplate<>(new DefaultKafkaProducerFactory<>(props));
    }

    @Scheduled(fixedDelayString = "${app.outbox.relay-delay-ms:2000}")
    @Transactional
    public void publishPendingEvents() {
        List<OutboxEvent> batch = outboxEventRepository.findTop50ByStatusOrderByCreatedAtAsc("PENDING");
        if (batch.isEmpty()) {
            return;
        }

        for (OutboxEvent event : batch) {
            try {
                // event.getPayload() is already a JSON string; StringSerializer writes raw UTF-8 JSON
                var result = rawStringKafkaTemplate
                        .send(event.getTopic(), event.getPartitionKey(), event.getPayload())
                        .get(5, TimeUnit.SECONDS);

                event.setStatus("SENT");
                event.setProcessedAt(Instant.now());
                event.setLastError(null);

                log.info(
                        "Outbox relayed id={} aggregateId={} -> topic={} partition={} offset={}",
                        event.getId(),
                        event.getAggregateId(),
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()
                );
            } catch (Exception ex) {
                int nextRetries = event.getRetryCount() + 1;
                event.setRetryCount(nextRetries);
                event.setLastError(truncate(ex.getMessage(), 950));
                if (nextRetries >= MAX_RETRIES) {
                    event.setStatus("FAILED");
                }
                log.warn(
                        "Outbox publish failed id={} retry={}/{} status={}: {}",
                        event.getId(),
                        nextRetries,
                        MAX_RETRIES,
                        event.getStatus(),
                        ex.getMessage()
                );
            }
        }
    }

    private String truncate(String value, int maxLen) {
        if (value == null) {
            return null;
        }
        return value.length() <= maxLen ? value : value.substring(0, maxLen);
    }
}