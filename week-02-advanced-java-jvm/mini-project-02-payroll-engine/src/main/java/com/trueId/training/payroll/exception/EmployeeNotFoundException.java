package com.trueId.training.payroll.exception;

public class EmployeeNotFoundException extends PayrollException {

    public EmployeeNotFoundException(String id) {
        super("Employee not found: " + id);
    }
}