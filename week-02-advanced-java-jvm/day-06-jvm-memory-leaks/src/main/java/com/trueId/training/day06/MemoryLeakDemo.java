package com.trueId.training.day06;

import java.util.ArrayList;
import java.util.List;

public class MemoryLeakDemo {

    private static final List<Employee> employees = new ArrayList<>();
    public static void main(String[] args) throws InterruptedException {
        int employeeId = 1;
        while (true) {
            Employee employee = new Employee(employeeId++, 32);
            employees.add(employee);
            if (employeeId % 10000 == 0) {
                System.out.println("Employees stored: " + employees.size());
                System.out.println("Memory currently used: "
                        + (Runtime.getRuntime().totalMemory()
                        - Runtime.getRuntime().freeMemory()) / (1024 * 1024)
                        + " MB");
                Thread.sleep(500);
            }
        }
    }
    record Employee(int id, int age) {}
}