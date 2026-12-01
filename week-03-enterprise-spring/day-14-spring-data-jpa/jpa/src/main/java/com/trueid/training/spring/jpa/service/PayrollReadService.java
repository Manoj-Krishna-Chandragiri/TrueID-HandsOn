package  com.trueid.training.spring.jpa.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PayrollReadService {
    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public void generateConsistentReport() {
        // Read related payroll data here within one transaction.
        // Actual isolation guarantees depend on the database engine.
    }
}
