package com.trueId.training.day04;

import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.SampleEmployees;
import java.util.Optional;

public class OptionalStreamDemo {
    public static void main(String[] args) {
        Optional<EmployeeRecord> highestPaid=SampleEmployees.create().stream().max((a,b) -> Double.compare(a.monthlySalary(),b.monthlySalary()));
        highestPaid.map(EmployeeRecord::name).ifPresentOrElse(System.out::println,() -> System.out.println("No employees"));

        double annualPayroll=SampleEmployees.create().stream().mapToDouble(employee -> employee.monthlySalary()*12).reduce(0,Double::sum);
        System.out.printf("Annual payroll: %.2f%n",annualPayroll);
    }
}
