package  com.trueid.training.spring.jpa.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateEmployeeRequest(
        String name,
        String email,
        BigDecimal salary,
        LocalDate joiningDate,
        Long departmentId
) {}
