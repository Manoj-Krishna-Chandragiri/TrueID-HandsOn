package com.trueid.training.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record EmployeeResponse(
        Long id,
        String fullName,
        String email,
        String department,
        BigDecimal salary,
        Instant createdAt,
        Instant updatedAt
) {}