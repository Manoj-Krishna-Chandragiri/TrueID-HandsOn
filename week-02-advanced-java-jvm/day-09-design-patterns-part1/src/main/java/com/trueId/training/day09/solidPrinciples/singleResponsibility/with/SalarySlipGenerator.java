
package com.trueId.training.day09.solidPrinciples.singleResponsibility.with;

public class SalarySlipGenerator {

    public void generate(Employee employee, double salary) {

        System.out.println("Salary Slip");
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getName());
        System.out.println("Employee Mail: "+employee.getEmail());
        System.out.println("Final Salary: " + salary);
    }
}
