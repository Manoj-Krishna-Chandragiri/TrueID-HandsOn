package in.trueid.hr.attendance.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationClient {

    private final RestClient restClient;

    @CircuitBreaker(name = "notificationService", fallbackMethod = "notificationFallback")
    @Retry(name = "notificationService")
    public void sendAttendanceNotification(
            Long employeeId,
            String subject,
            String message
    ) {
        sendAttendanceNotification(employeeId, subject, message, "EMAIL");
    }

    public void sendAttendanceNotification(
            Long employeeId,
            String subject,
            String message,
            String channel
    ) {
        if (employeeId == null) {
            log.warn("Skipping attendance notification because employeeId is null");
            return;
        }

        String resolvedChannel = (channel == null || channel.isBlank())
                ? "EMAIL"
                : channel.trim().toUpperCase();

        NotificationRequest payload = new NotificationRequest(
                employeeId,
                null,
                subject,
                message,
                resolvedChannel
        );

        restClient.post()
                .uri("http://NOTIFICATION-SERVICE/api/notifications")
                .contentType(MediaType.APPLICATION_JSON)
                .body(payload)
                .retrieve()
                .toBodilessEntity();

        log.info(
                "Sent {} attendance notification to NOTIFICATION-SERVICE for employeeId={}",
                resolvedChannel,
                employeeId
        );
    }

    private void notificationFallback(
            Long employeeId,
            String subject,
            String message,
            Throwable ex
    ) {
        log.warn(
                "Fallback triggered for attendance notification to NOTIFICATION-SERVICE for employeeId={}, subject='{}': {}",
                employeeId,
                subject,
                ex.getMessage()
        );
    }

    public record NotificationRequest(
            Long employeeId,
            String recipient,
            String subject,
            String message,
            String channel
    ) {
    }
}