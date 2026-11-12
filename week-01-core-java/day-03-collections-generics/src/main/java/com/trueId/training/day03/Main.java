package com.trueId.training.day03;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> masterRoster = new ArrayList<>(List.of(
                new Employee("TID-201", "Manoj Krishna", "Engineering", 125000.0, 4),
                new Employee("TID-202", "Sri Ram Prasad", "Engineering", 140000.0, 6),
                new Employee("TID-203", "Vinay Karthik", "Product", 95000.0, 3),
                new Employee("TID-204", "Ananya Rao", "Cybersecurity", 115000.0, 5),
                new Employee("TID-201", "Manoj Krishna (Duplicate Entry)", "Engineering", 125000.0, 4)
        ));
        System.out.println("=== 1. DUPLICATE DETECTION ===");
        Set<Employee> duplicates = EmployeeSearchEngine.findDuplicates(masterRoster);
        duplicates.forEach(dup -> System.out.println("Duplicate found -> ID: " + dup.empId() + " | " + dup.fullName()));
        List<Employee> uniqueEmployees = new ArrayList<>(new LinkedHashSet<>(masterRoster));
        System.out.println("\n=== 2. GENERIC FILTERING (Experience >= 5 Years) ===");
        List<Employee> seniorDevs = EmployeeSearchEngine.filter(uniqueEmployees, e -> e.experienceYears() >= 5);
        seniorDevs.forEach(emp -> System.out.printf("Senior: %s (%d yrs)%n", emp.fullName(), emp.experienceYears()));
        System.out.println("\n=== 3. GROUPING BY DEPARTMENT ===");
        Map<String, List<Employee>> deptGroup = EmployeeSearchEngine.groupByDepartment(uniqueEmployees);
        deptGroup.forEach((dept, list) -> {
            System.out.println("Department: " + dept);
            list.forEach(emp -> System.out.println("    - " + emp.fullName()));
        });
        System.out.println("\n=== 4. AGGREGATION: AVERAGE SALARY BY DEPARTMENT ===");
        Map<String, Double> avgSalaries = EmployeeSearchEngine.calculateAverageSalaryByDepartment(uniqueEmployees);
        avgSalaries.forEach((dept, avg) -> System.out.printf("Department [%s] Average Salary: $%.2f%n", dept, avg));
        System.out.println("\n=== 5. SORTING USING COMPARATOR (Salary Descending) ===");
        uniqueEmployees.sort((e1, e2) -> Double.compare(e2.salary(), e1.salary()));
        uniqueEmployees.forEach(emp -> System.out.printf("%s -> $%.2f%n", emp.fullName(), emp.salary()));
    }
}