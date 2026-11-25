package com.trueId.training.payroll.strategy;

import com.trueId.training.payroll.domain.Employee;

import java.math.BigDecimal;

public interface SalaryCalculationStrategy {

    BigDecimal grossPay(Employee employee);
}