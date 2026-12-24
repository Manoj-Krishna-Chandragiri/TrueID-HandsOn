package in.trueid.hr.notification.service;

import in.trueid.hr.notification.client.EmployeeClient;
import in.trueid.hr.notification.dto.NotificationRequest;
import in.trueid.hr.notification.entity.Notification;
import in.trueid.hr.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmployeeClient employeeClient;

    public Notification sendNotification(NotificationRequest request) {
        if (request == null || request.getEmployeeId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "employeeId is required");
        }

        // Fetch employee outside any DB transaction to avoid holding connections during network I/O
        EmployeeClient.EmployeeSummary employee = employeeClient.getEmployeeById(request.getEmployeeId());

        String resolvedRecipient = getResolvedRecipient(request, employee);

        String resolvedChannel = (request.getChannel() == null || request.getChannel().isBlank())
                ? "EMAIL"
                : request.getChannel().trim().toUpperCase();

        String resolvedSubject = (request.getSubject() == null || request.getSubject().isBlank())
                ? "Notification"
                : request.getSubject().trim();

        String resolvedMessage = request.getMessage() == null
                ? ""
                : request.getMessage().trim();

        Notification notification = Notification.builder()
                .employeeId(request.getEmployeeId())
                .recipient(resolvedRecipient)
                .subject(resolvedSubject)
                .message(resolvedMessage)
                .channel(resolvedChannel)
                .status("SENT")
                .build();

        Notification saved = saveNotification(notification);
        log.info(
                "Dispatched {} notification id={} to {} for employeeId={} (employeeName={})",
                saved.getChannel(),
                saved.getId(),
                saved.getRecipient(),
                saved.getEmployeeId(),
                employee.name()
        );
        return saved;
    }

    @Transactional
    protected Notification saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    private static @NonNull String getResolvedRecipient(NotificationRequest request, EmployeeClient.EmployeeSummary employee) {
        String rawRecipient = request.getRecipient();
        String resolvedRecipient = (rawRecipient == null
                || rawRecipient.isBlank()
                || "PENDING".equalsIgnoreCase(rawRecipient.trim()))
                ? employee.email()
                : rawRecipient.trim();

        if (resolvedRecipient == null || resolvedRecipient.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Recipient is required when employee has no email"
            );
        }
        return resolvedRecipient;
    }

    @Transactional(readOnly = true)
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Notification not found with id: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<Notification> getNotificationsByEmployeeId(Long employeeId) {
        return notificationRepository.findByEmployeeIdOrderByCreatedAtDesc(employeeId);
    }

    @Transactional(readOnly = true)
    public List<Notification> getAllNotifications(String status) {
        if (status != null && !status.isBlank()) {
            return notificationRepository.findByStatusOrderByCreatedAtDesc(status.trim().toUpperCase());
        }
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public void deleteNotification(Long id) {
        Notification existing = getNotificationById(id);
        notificationRepository.delete(existing);
    }
}