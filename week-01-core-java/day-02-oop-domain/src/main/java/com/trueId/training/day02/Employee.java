package com.trueId.training.day02;

public record Employee(String empId, String fullName, Department department, EmploymentType employmentType, Designation designation) implements Comparable<Employee>{
    @Override
    public int compareTo(Employee other){
        return this.empId.compareTo(other.empId);
    }
}
