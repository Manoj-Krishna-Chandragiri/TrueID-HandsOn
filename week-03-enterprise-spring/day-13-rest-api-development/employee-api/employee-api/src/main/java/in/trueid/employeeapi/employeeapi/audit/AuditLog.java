package in.trueid.employeeapi.employeeapi.audit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, length = 100)
    private String action;

    @Column(nullable = false, length = 100)
    private String entity;

    @Column(length = 100)
    private String targetId;

    @Column(nullable = false, length = 150)
    private String methodName;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(length = 500)
    private String details;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public AuditLog(
            String username,
            String action,
            String entity,
            String targetId,
            String methodName,
            String status,
            String details,
            LocalDateTime createdAt
    ) {
        this.username = username;
        this.action = action;
        this.entity = entity;
        this.targetId = targetId;
        this.methodName = methodName;
        this.status = status;
        this.details = details;
        this.createdAt = createdAt;
    }
}