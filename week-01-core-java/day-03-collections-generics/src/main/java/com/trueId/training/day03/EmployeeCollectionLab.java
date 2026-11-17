package com.trueId.training.day03;

import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.SampleEmployees;
import java.util.*;
import java.util.function.Predicate;

public class EmployeeCollectionLab {
    public static void main(String[] args) {
        List<EmployeeRecord> employees=SampleEmployees.create();
        Map<Integer,EmployeeRecord> byId=new HashMap<>();
        employees.forEach(employee -> byId.put(employee.id(),employee));

        Set<String> departments=new TreeSet<>();
        employees.forEach(employee -> departments.add(employee.department().name()));

        List<EmployeeRecord> highEarners=new ArrayList<>(filter(employees,employee -> employee.monthlySalary()>=60000));
        highEarners.sort(Comparator.comparingDouble(EmployeeRecord::monthlySalary).reversed());

        System.out.println("Employee count: "+byId.size());
        System.out.println("Departments: "+departments);
        highEarners.forEach(System.out::println);
    }

    public static <T> List<T> filter(Collection<T> values,Predicate<T> condition) {
        return values.stream().filter(condition).toList();
    }
}
