package com.trueId.training.payroll.strategy;

import java.math.BigDecimal;

public class NewTaxRegimeStrategy implements TaxCalculationStrategy {

    public BigDecimal calculate(BigDecimal gross) {
        return gross.multiply(new BigDecimal("0.10"));
    }
}