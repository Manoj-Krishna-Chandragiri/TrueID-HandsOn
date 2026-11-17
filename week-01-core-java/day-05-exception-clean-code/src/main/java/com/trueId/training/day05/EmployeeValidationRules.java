package com.trueId.training.day05;

import com.trueId.training.shared.EmployeeRecord;

public final class EmployeeValidationRules {
    private EmployeeValidationRules() {}

    public static void validate(EmployeeRecord employee) {
        if(employee==null) throw new EmployeeValidationException("Employee cannot be null");
        if(employee.name().length()<2) throw new EmployeeValidationException("Employee name must contain at least 2 characters");
        if(employee.monthlySalary()<=0) throw new EmployeeValidationException("Monthly salary must be greater than zero");
    }
}
