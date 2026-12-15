package in.trueid.hr.attendance.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationClient {

    private final RestClient restClient;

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

        try {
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
        } catch (RestClientException ex) {
            log.warn(
                    "Could not deliver {} attendance notification to NOTIFICATION-SERVICE for employeeId={}: {}",
                    resolvedChannel,
                    employeeId,
                    ex.getMessage(),
                    ex
            );
        }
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