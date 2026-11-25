package com.trueId.training.payroll.builder;

import com.trueId.training.payroll.domain.PayrollResult;

import java.math.BigDecimal;

public class PayrollResultBuilder {

    private String id;
    private String name;

    private BigDecimal gross = BigDecimal.ZERO;
    private BigDecimal tax = BigDecimal.ZERO;
    private BigDecimal deductions = BigDecimal.ZERO;

    public PayrollResultBuilder employee(String id, String name) {
        this.id = id;
        this.name = name;
        return this;
    }

    public PayrollResultBuilder gross(BigDecimal v) {
        gross = v;
        return this;
    }

    public PayrollResultBuilder tax(BigDecimal v) {
        tax = v;
        return this;
    }

    public PayrollResultBuilder deductions(BigDecimal v) {
        deductions = v;
        return this;
    }

    public PayrollResult build() {
        return new PayrollResult(
                id,
                name,
                gross,
                tax,
                deductions,
                gross.subtract(tax).subtract(deductions)
        );
    }
}