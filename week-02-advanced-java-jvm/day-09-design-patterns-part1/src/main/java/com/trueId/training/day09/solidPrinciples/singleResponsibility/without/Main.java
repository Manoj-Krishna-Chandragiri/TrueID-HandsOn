package com.trueId.training.day09.solidPrinciples.singleResponsibility.without;

class Employee {

    int id;
    String name;
    double salary;
    String email;

    void displayEmployee() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Employee Mail: "+email);
    }

    double calculateSalary() {
        return salary + 10000;
    }

    void generateSalarySlip() {
        System.out.println("Salary Slip");
        System.out.println("Employee: " + name);
        System.out.println("Employee Email: "+email);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.id = 101;
        emp.name = "Manoj";
        emp.salary = 30000;
        emp.email="manojkrishna.ch@trueid.in";

        emp.displayEmployee();

        System.out.println("Final Salary: " + emp.calculateSalary());

        emp.generateSalarySlip();
    }
}
