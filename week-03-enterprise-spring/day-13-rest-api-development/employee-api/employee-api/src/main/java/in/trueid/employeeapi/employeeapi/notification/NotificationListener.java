package in.trueid.employeeapi.employeeapi.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);

    @Async("notificationExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onLeaveStatusChanged(LeaveStatusChangedEvent event) {
        try {
            log.info(
                    "ASYNC_NOTIF | type=LEAVE_{} | leaveId={} | empId={} ({}) | email={} | period={} to {}",
                    event.status(),
                    event.leaveId(),
                    event.employeeId(),
                    event.employeeName(),
                    event.employeeEmail(),
                    event.startDate(),
                    event.endDate()
            );
        } catch (Exception ex) {
            log.warn("Failed to send leave notification for leaveId={}: {}", event.leaveId(), ex.getMessage());
        }
    }

    @Async("notificationExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onEmployeeCreated(EmployeeCreatedEvent event) {
        try {
            log.info(
                    "ASYNC_NOTIF | type=WELCOME_EMPLOYEE | empId={} | name={} | email={} | dept={}",
                    event.employeeId(),
                    event.name(),
                    event.email(),
                    event.departmentName()
            );
        } catch (Exception ex) {
            log.warn("Failed to send welcome notification for empId={}: {}", event.employeeId(), ex.getMessage());
        }
    }
}