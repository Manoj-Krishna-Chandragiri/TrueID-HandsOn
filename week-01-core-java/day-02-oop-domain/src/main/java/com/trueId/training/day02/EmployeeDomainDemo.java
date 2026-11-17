package com.trueId.training.day02;

import com.trueId.training.shared.DepartmentInfo;
import com.trueId.training.shared.DesignationInfo;
import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.EmploymentCategory;

public class EmployeeDomainDemo {
    public static void main(String[] args) {
        DepartmentInfo department=new DepartmentInfo(1,"Engineering");
        DesignationInfo designation=new DesignationInfo(1,"Software Engineer");
        EmployeeRecord employee=new EmployeeRecord(101,"Ananya",department,designation, EmploymentCategory.FULL_TIME,65000);
        printDetails(employee);
    }

    private static void printDetails(EmployeeRecord employee) {
        System.out.println(employee);
        System.out.println("Annual salary: "+employee.monthlySalary()*12);
    }
}
