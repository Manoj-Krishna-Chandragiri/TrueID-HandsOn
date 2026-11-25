package com.trueId.training.day09.solidPrinciples.singleResponsibility.with;

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee(101, "Manoj", 30000, "manojkrishna.ch@trueid.in");

        SalaryCalculator calculator = new SalaryCalculator();

        double salary = calculator.calculate(emp);

        SalarySlipGenerator generator = new SalarySlipGenerator();

        generator.generate(emp, salary);
    }
}
