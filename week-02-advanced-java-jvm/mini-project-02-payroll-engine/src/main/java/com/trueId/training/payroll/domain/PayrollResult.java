package com.trueId.training.payroll.domain;

import java.math.BigDecimal;

public record PayrollResult(
        String employeeId,
        String employeeName,
        BigDecimal grossPay,
        BigDecimal tax,
        BigDecimal deductions,
        BigDecimal netPay
) {

    public PayrollResult {
        if (netPay.signum() < 0) {
            throw new IllegalArgumentException("Net pay cannot be negative");
        }
    }
}