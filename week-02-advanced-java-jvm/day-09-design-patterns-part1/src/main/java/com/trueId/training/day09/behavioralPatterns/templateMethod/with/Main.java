package com.trueId.training.day09.behavioralPatterns.templateMethod.with;

public class Main {

    public static void main(String[] args) {

        PayrollProcessor permanent = new PermanentPayroll();

        permanent.processPayroll();

        System.out.println();

        PayrollProcessor contract = new ContractPayroll();

        contract.processPayroll();
    }
}