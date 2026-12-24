package in.trueid.hr.attendance.outbox;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "outbox_events", indexes={@Index(name = "idx_outbox_status_created", columnList = "status, created_at")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aggregate_type", nullable = false, length = 64)
    private String aggregateType; // e.g. "ATTENDANCE"

    @Column(name = "aggregate_id", nullable = false, length = 64)
    private String aggregateId; // e.g. attendance.id

    @Column(name = "event_type", nullable = false, length = 128)
    private String eventType; // e.g. "AttendanceMarkedEvent"

    @Column(name = "topic", nullable = false, length = 128)
    private String topic; // e.g. "attendance.marked"

    @Column(name = "partition_key", nullable = false, length = 128)
    private String partitionKey; // e.g. String.valueOf(employeeId)

    @Lob
    @Column(name = "payload", nullable = false, columnDefinition = "TEXT")
    private String payload; // JSON string of AttendanceMarkedEvent

    @Column(name = "status", nullable = false, length = 32)
    private String status; // PENDING, SENT, FAILED

    @Column(name = "retry_count", nullable = false)
    private int retryCount;

    @Column(name = "last_error", length = 1000)
    private String lastError;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "processed_at")
    private Instant processedAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
        if (status == null) {
            status = "PENDING";
        }
    }
}