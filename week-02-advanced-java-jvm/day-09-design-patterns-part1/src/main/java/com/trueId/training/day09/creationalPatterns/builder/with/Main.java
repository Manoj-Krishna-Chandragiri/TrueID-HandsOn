package com.trueId.training.day09.creationalPatterns.builder.with;

public class Main {

    public static void main(String[] args) {

        Employee employee = new EmployeeBuilder(
                101,
                "John",
                "IT",
                75000
        )
                .email("john@example.com")
                .phone("9876543210")
                .address("Hyderabad")
                .build();

        employee.display();
    }
}