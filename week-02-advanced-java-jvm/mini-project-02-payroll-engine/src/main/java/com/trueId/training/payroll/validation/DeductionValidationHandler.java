package com.trueId.training.payroll.validation;

import com.trueId.training.payroll.domain.PayrollRequest;

public class DeductionValidationHandler extends PayrollValidationHandler {

    protected void check(PayrollRequest r) {

        if (r.extraDeduction().signum() < 0) {
            throw new IllegalArgumentException("Deduction cannot be negative");
        }
    }
}