package com.trueId.training.day09.creationalPatterns.builder.with;

public class Employee {

    private final int id;
    private final String name;
    private final String department;
    private final double salary;
    private final String email;
    private final String phone;
    private final String address;

    Employee(
            int id,
            String name,
            String department,
            double salary,
            String email,
            String phone,
            String address) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
    }
}