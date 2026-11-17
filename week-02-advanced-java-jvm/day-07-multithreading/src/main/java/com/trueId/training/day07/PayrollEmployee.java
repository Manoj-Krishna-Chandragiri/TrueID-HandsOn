package com.trueId.training.day07;

import java.math.BigDecimal;

public record PayrollEmployee(int id, String name, BigDecimal monthlySalary) {
    public PayrollEmployee {
        if(id<=0) throw new IllegalArgumentException("Invalid employee ID");
        if(name==null || name.isBlank()) throw new IllegalArgumentException("Invalid employee name");
        if(monthlySalary==null || monthlySalary.signum()<0) throw new IllegalArgumentException("Invalid salary");
    }
}