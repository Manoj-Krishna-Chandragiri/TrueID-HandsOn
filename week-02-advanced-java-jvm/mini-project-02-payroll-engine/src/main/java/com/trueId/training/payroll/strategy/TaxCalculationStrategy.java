package com.trueId.training.payroll.strategy;

import java.math.BigDecimal;

public interface TaxCalculationStrategy {

    BigDecimal calculate(BigDecimal grossPay);
}