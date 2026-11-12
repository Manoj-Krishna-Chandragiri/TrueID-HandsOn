package com.trueId.training.day03;

public record Employee(String empId,String fullName,String department,double salary,int experienceYears)implements Comparable<Employee>{

    @Override
    public int compareTo(Employee other){
        return this.empId.compareTo(other.empId);
    }
}