package com.trueId.training.day04;

import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.SampleEmployees;
import java.util.*;
import java.util.stream.Collectors;

public class PayrollStreamLab {
    public static void main(String[] args) {
        List<EmployeeRecord> employees=SampleEmployees.create();
        Map<String,Double> salaryByDepartment=employees.stream().collect(Collectors.groupingBy(e -> e.department().name(),Collectors.summingDouble(EmployeeRecord::monthlySalary)));
        Map<String,Long> countByDepartment=employees.stream().collect(Collectors.groupingBy(e -> e.department().name(),Collectors.counting()));
        double monthlyPayroll=employees.stream().mapToDouble(EmployeeRecord::monthlySalary).sum();
        double averageSalary=employees.stream().mapToDouble(EmployeeRecord::monthlySalary).average().orElse(0);

        System.out.println("Department salary totals: "+salaryByDepartment);
        System.out.println("Department employee counts: "+countByDepartment);
        System.out.printf("Monthly payroll: %.2f%n",monthlyPayroll);
        System.out.printf("Average salary: %.2f%n",averageSalary);
        employees.stream().filter(e -> e.monthlySalary()>50000).map(EmployeeRecord::name).sorted().forEach(System.out::println);
    }
}
