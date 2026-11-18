
package com.trueId.training.day09.solidPrinciples.singleResponsibility.without;

class Employee {

    int id;
    String name;
    double salary;

    void displayEmployee() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    double calculateSalary() {
        return salary + 5000;
    }

    void generateSalarySlip() {
        System.out.println("Salary Slip");
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.id = 101;
        emp.name = "John";
        emp.salary = 30000;

        emp.displayEmployee();

        System.out.println("Final Salary: " + emp.calculateSalary());

        emp.generateSalarySlip();
    }
}
