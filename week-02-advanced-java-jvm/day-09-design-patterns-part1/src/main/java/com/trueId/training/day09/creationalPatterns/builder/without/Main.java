package com.trueId.training.day09.creationalPatterns.builder.without;

public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee(
                101,
                "John",
                "IT",
                75000,
                "john@example.com",
                "9876543210",
                "Hyderabad"
        );

        employee.display();
    }
}