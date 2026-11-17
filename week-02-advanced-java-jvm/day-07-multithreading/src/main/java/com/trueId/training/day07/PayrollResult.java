package com.trueId.training.day07;

import java.math.BigDecimal;

public record PayrollResult(
        PayrollEmployee employee, BigDecimal grossSalary,
        BigDecimal tax, BigDecimal netSalary, String threadName
) {
}