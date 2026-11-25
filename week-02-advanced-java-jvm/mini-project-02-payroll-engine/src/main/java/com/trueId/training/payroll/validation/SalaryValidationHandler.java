package com.trueId.training.payroll.validation;

import com.trueId.training.payroll.domain.PayrollRequest;

public class SalaryValidationHandler extends PayrollValidationHandler {

    protected void check(PayrollRequest r) {

        if (r.employee().monthlyBaseSalary().signum() <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
    }
}