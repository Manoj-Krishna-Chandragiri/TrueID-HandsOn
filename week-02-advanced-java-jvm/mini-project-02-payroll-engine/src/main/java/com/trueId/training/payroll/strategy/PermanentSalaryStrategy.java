package com.trueId.training.payroll.strategy;

import com.trueId.training.payroll.domain.Employee;

import java.math.BigDecimal;

public class PermanentSalaryStrategy implements SalaryCalculationStrategy {

    public BigDecimal grossPay(Employee e) {
        return e.monthlyBaseSalary().multiply(new BigDecimal("1.10"));
    }
}