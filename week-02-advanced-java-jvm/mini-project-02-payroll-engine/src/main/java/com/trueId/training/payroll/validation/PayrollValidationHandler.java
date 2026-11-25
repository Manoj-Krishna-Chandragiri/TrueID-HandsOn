package com.trueId.training.payroll.validation;

import com.trueId.training.payroll.domain.PayrollRequest;

public abstract class PayrollValidationHandler {

    private PayrollValidationHandler next;

    public PayrollValidationHandler linkWith(PayrollValidationHandler next) {
        this.next = next;
        return next;
    }

    public final void validate(PayrollRequest request) {

        check(request);

        if (next != null) {
            next.validate(request);
        }
    }

    protected abstract void check(PayrollRequest request);
}