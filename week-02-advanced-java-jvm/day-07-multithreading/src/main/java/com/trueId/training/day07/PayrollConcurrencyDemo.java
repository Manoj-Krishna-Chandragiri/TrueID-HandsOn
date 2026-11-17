package com.trueId.training.day07;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class PayrollConcurrencyDemo {

    public static void main(String[] args) {

        List<PayrollEmployee> employees=List.of(
                new PayrollEmployee(101,"Rahul",new BigDecimal("50000")),
                new PayrollEmployee(102,"Priya",new BigDecimal("60000")),
                new PayrollEmployee(103,"Arun",new BigDecimal("45000")),
                new PayrollEmployee(104,"Sneha",new BigDecimal("70000")),
                new PayrollEmployee(105,"Kiran",new BigDecimal("55000")),
                new PayrollEmployee(106,"Divya",new BigDecimal("65000"))
        );

        try(ConcurrentPayrollEngine engine=new ConcurrentPayrollEngine()) {

            System.out.println("========== CONCURRENT PAYROLL ENGINE ==========");

            CompletableFuture<ConcurrentPayrollEngine.PayrollSummary> future=engine.processPayroll(employees);

            System.out.println("Payroll processing started...");

            ConcurrentPayrollEngine.PayrollSummary summary=future.join();

            System.out.println("\n========== PAYROLL SUMMARY ==========");
            System.out.println("Total Employees: "+summary.totalEmployees());
            System.out.println("Successfully Processed: "+summary.successful());
            System.out.println("Failed: "+summary.failed());
            System.out.println("Total Gross Salary: "+summary.totalGross());
            System.out.println("Total Tax: "+summary.totalTax());
            System.out.println("Total Net Salary: "+summary.totalNet());

            System.out.println("\n========== INDIVIDUAL PAYROLL ==========");

            engine.getResults().values().forEach(result -> {
                System.out.println("\nEmployee: "+result.employee().name());
                System.out.println("Gross: "+result.grossSalary());
                System.out.println("Tax: "+result.tax());
                System.out.println("Net: "+result.netSalary());
                System.out.println("Thread: "+result.threadName());
            });
        }
    }
}