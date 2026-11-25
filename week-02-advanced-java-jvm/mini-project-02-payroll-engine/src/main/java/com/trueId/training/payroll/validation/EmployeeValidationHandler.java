package com.trueId.training.payroll.validation;

import com.trueId.training.payroll.domain.PayrollRequest;

public class EmployeeValidationHandler extends PayrollValidationHandler {

    protected void check(PayrollRequest r) {

        if (r.employee() == null) {
            throw new IllegalArgumentException("Employee is required");
        }
    }
}