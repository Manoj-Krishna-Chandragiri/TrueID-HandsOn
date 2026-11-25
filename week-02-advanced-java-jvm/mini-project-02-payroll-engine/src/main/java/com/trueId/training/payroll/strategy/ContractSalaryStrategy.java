package com.trueId.training.payroll.strategy;

import com.trueId.training.payroll.domain.Employee;

import java.math.BigDecimal;

public class ContractSalaryStrategy implements SalaryCalculationStrategy {

    public BigDecimal grossPay(Employee e) {
        return e.monthlyBaseSalary();
    }
}