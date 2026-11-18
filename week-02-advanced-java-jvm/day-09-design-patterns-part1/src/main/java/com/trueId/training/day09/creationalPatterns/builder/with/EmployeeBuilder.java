package com.trueId.training.day09.creationalPatterns.builder.with;

public class EmployeeBuilder {

    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;
    private String phone;
    private String address;

    public EmployeeBuilder(
            int id,
            String name,
            String department,
            double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public EmployeeBuilder email(String email) {

        this.email = email;
        return this;
    }

    public EmployeeBuilder phone(String phone) {

        this.phone = phone;
        return this;
    }

    public EmployeeBuilder address(String address) {

        this.address = address;
        return this;
    }

    public Employee build() {

        return new Employee(
                id,
                name,
                department,
                salary,
                email,
                phone,
                address
        );
    }
}