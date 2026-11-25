package com.trueId.training.day09.behavioralPatterns.templateMethod.with;

public class ContractPayroll extends PayrollProcessor {

    @Override
    protected void calculateSalary() {
        System.out.println("Calculating contract employee salary");
    }

    @Override
    protected void calculateDeductions() {
        System.out.println("Calculating contract deductions");
    }
}