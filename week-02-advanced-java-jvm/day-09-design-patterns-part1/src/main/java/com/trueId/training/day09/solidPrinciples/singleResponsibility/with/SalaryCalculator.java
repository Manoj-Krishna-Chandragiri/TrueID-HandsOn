
package com.trueId.training.day09.solidPrinciples.singleResponsibility.with;

public class SalaryCalculator {

    public double calculate(Employee employee) {

        return employee.getSalary() + 10000;
    }
}
