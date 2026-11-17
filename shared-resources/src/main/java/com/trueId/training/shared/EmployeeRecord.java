package com.trueId.training.shared;

import java.util.Objects;

public final class EmployeeRecord implements Comparable<EmployeeRecord> {
    private final int id;
    private final String name;
    private final DepartmentInfo department;
    private final DesignationInfo designation;
    private final EmploymentCategory employmentCategory;
    private final double monthlySalary;

    public EmployeeRecord(int id,String name,DepartmentInfo department,DesignationInfo designation,EmploymentCategory employmentCategory,double monthlySalary) {
        if(id<=0) throw new IllegalArgumentException("Employee id must be positive");
        if(name==null || name.isBlank()) throw new IllegalArgumentException("Employee name is required");
        if(monthlySalary<0 || !Double.isFinite(monthlySalary)) throw new IllegalArgumentException("Salary must be zero or more");
        this.id=id;
        this.name=name.trim();
        this.department=Objects.requireNonNull(department);
        this.designation=Objects.requireNonNull(designation);
        this.employmentCategory=Objects.requireNonNull(employmentCategory);
        this.monthlySalary=monthlySalary;
    }

    public int id() { return id; }
    public String name() { return name; }
    public DepartmentInfo department() { return department; }
    public DesignationInfo designation() { return designation; }
    public EmploymentCategory employmentCategory() { return employmentCategory; }
    public double monthlySalary() { return monthlySalary; }

    @Override
    public int compareTo(EmployeeRecord other) { return Integer.compare(id,other.id); }

    @Override
    public boolean equals(Object object) {
        if(this==object) return true;
        if(!(object instanceof EmployeeRecord other)) return false;
        return id==other.id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }

    @Override
    public String toString() {
        return "%d | %s | %s | %s | %s | %.2f".formatted(id,name,department.name(),designation.title(),employmentCategory,monthlySalary);
    }
}
