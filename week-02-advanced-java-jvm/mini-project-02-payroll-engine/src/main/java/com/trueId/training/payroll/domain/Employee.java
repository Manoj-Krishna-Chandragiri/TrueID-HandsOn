package com.trueId.training.payroll.domain;

import java.math.BigDecimal;

public record Employee(
        String id,
        String name,
        String employmentType,
        BigDecimal monthlyBaseSalary
) {

    public Employee {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Employee id required");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name required");
        }

        if (employmentType == null || employmentType.isBlank()) {
            throw new IllegalArgumentException("Employment type required");
        }

        if (monthlyBaseSalary == null || monthlyBaseSalary.signum() <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
    }
}