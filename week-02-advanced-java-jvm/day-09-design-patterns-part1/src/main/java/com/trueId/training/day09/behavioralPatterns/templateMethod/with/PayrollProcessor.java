package com.trueId.training.day09.behavioralPatterns.templateMethod.with;

public abstract class PayrollProcessor {

    public final void processPayroll() {
        calculateSalary();
        calculateDeductions();
        generateReport();
    }

    protected abstract void calculateSalary();

    protected abstract void calculateDeductions();

    private void generateReport() {
        System.out.println("Payroll report generated");
    }
}