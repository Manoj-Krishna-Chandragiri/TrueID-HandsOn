package com.trueId.training.shared;

public record DepartmentInfo(int id,String name) {
    public DepartmentInfo {
        if(id<=0 || name==null || name.isBlank()) throw new IllegalArgumentException("Invalid department");
        name=name.trim();
    }
}
