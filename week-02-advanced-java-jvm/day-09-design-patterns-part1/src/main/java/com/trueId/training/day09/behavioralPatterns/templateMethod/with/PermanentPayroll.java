package com.trueId.training.day09.behavioralPatterns.templateMethod.with;

public class PermanentPayroll extends PayrollProcessor {

    @Override
    protected void calculateSalary() {
        System.out.println("Calculating permanent employee salary");
    }

    @Override
    protected void calculateDeductions() {
        System.out.println("Calculating PF and tax deductions");
    }
}