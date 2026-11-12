package com.trueId.training.day03;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeSearchEngine {

    public static List<Employee> filter(Collection<? extends Employee> employees, Predicate<? super Employee> predicate) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (predicate.test(e)) {
                result.add(e);
            }
        }
        return result;
    }

    public static Set<Employee> findDuplicates(List<Employee> employeeList) {
        Set<String> seenIds = new HashSet<>();
        Set<Employee> duplicates = new HashSet<>();

        for (Employee e : employeeList) {
            if (!seenIds.add(e.empId())) {
                duplicates.add(e);
            }
        }
        return duplicates;
    }

    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::department));
    }

    public static Map<String, Double> calculateAverageSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)
                ));
    }
}