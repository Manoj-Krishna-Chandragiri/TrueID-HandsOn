package in.trueid.hr.notification.service;

import in.trueid.hr.notification.client.EmployeeClient;
import in.trueid.hr.notification.dto.NotificationRequest;
import in.trueid.hr.notification.entity.Notification;
import in.trueid.hr.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmployeeClient employeeClient;

    public Notification sendNotification(NotificationRequest request) {
        EmployeeClient.EmployeeSummary employee = employeeClient.getEmployeeById(request.getEmployeeId());

        String resolvedRecipient = (request.getRecipient() == null || request.getRecipient().isBlank())
                ? employee.email()
                : request.getRecipient().trim();

        if (resolvedRecipient == null || resolvedRecipient.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Recipient is required when employee has no email"
            );
        }

        String resolvedChannel = (request.getChannel() == null || request.getChannel().isBlank())
                ? "EMAIL"
                : request.getChannel().trim().toUpperCase();

        Notification notification = Notification.builder()
                .employeeId(request.getEmployeeId())
                .recipient(resolvedRecipient)
                .subject(request.getSubject().trim())
                .message(request.getMessage().trim())
                .channel(resolvedChannel)
                .status("SENT")
                .build();

        Notification saved = notificationRepository.save(notification);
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

    public void deleteNotification(Long id) {
        Notification existing = getNotificationById(id);
        notificationRepository.delete(existing);
    }
}