package com.trueId.training.day09.behavioralPatterns.templateMethod.without;

class PermanentPayroll {
    public void processPayroll() {
        System.out.println("Calculating permanent employee salary");
        System.out.println("Calculating PF and tax deductions");
        System.out.println("Generating payroll report");
    }
}

class ContractPayroll {
    public void processPayroll() {
        System.out.println("Calculating contract employee salary");
        System.out.println("Calculating contract deductions");
        System.out.println("Generating payroll report");
    }
}

public class Main {
    public static void main(String[] args) {
        PermanentPayroll permanent = new PermanentPayroll();
        permanent.processPayroll();
        System.out.println();
        ContractPayroll contract = new ContractPayroll();
        contract.processPayroll();
    }
}