package com.trueId.training.shared;

import java.util.List;

public final class SampleEmployees {
    private static final DepartmentInfo ENGINEERING=new DepartmentInfo(1,"Engineering");
    private static final DepartmentInfo HR=new DepartmentInfo(2,"Human Resources");
    private static final DepartmentInfo FINANCE=new DepartmentInfo(3,"Finance");
    private static final DesignationInfo DEVELOPER=new DesignationInfo(1,"Software Engineer");
    private static final DesignationInfo LEAD=new DesignationInfo(2,"Team Lead");
    private static final DesignationInfo ANALYST=new DesignationInfo(3,"Analyst");

    private SampleEmployees() {}

    public static List<EmployeeRecord> create() {
        return List.of(
            new EmployeeRecord(101,"Ananya",ENGINEERING,DEVELOPER,EmploymentCategory.FULL_TIME,65000),
            new EmployeeRecord(102,"Rahul",ENGINEERING,LEAD,EmploymentCategory.FULL_TIME,90000),
            new EmployeeRecord(103,"Meera",HR,ANALYST,EmploymentCategory.FULL_TIME,52000),
            new EmployeeRecord(104,"Kiran",FINANCE,ANALYST,EmploymentCategory.CONTRACT,48000),
            new EmployeeRecord(105,"Arjun",ENGINEERING,DEVELOPER,EmploymentCategory.PART_TIME,40000)
        );
    }
}
