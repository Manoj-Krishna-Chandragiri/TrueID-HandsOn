package com.trueId.training.payroll.domain;

import java.math.BigDecimal;

public record PayrollRequest(
        Employee employee,
        TaxRegime taxRegime,
        BigDecimal extraDeduction
) {

    public PayrollRequest {
        if (employee == null || taxRegime == null) {
            throw new IllegalArgumentException("Employee and tax regime are required");
        }

        if (extraDeduction == null || extraDeduction.signum() < 0) {
            throw new IllegalArgumentException("Deduction cannot be negative");
        }
    }
}