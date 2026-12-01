package  com.trueid.training.spring.jpa.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeAuditService {
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(String message) {
        // Replace with an AuditLogRepository save in a production implementation.
        System.out.println("AUDIT: " + message);
    }
}
