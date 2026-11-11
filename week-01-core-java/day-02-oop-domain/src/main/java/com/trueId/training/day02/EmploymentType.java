package com.trueId.training.day02;

public sealed interface EmploymentType permits EmploymentType.Permanent, EmploymentType.Contract, EmploymentType.Intern {
    record Permanent(double baseSalary, double annualSalary) implements EmploymentType{}
    record Contract(double hourlyRate, int weeklyHours) implements EmploymentType{}
    record Intern(double monthlyStipend, double duration) implements EmploymentType{}
}