package com.trueid.training.mapper;

import com.trueid.training.dto.EmployeeRequest;
import com.trueid.training.dto.EmployeeResponse;
import com.trueid.training.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest req) {
        Employee emp = new Employee();
        emp.setFullName(req.fullName().trim());
        emp.setEmail(req.email().trim().toLowerCase());
        emp.setDepartment(req.department().trim());
        emp.setSalary(req.salary());
        return emp;
    }

    public void updateEntity(Employee emp, EmployeeRequest req) {
        emp.setFullName(req.fullName().trim());
        emp.setEmail(req.email().trim().toLowerCase());
        emp.setDepartment(req.department().trim());
        emp.setSalary(req.salary());
    }

    public EmployeeResponse toResponse(Employee emp) {
        return new EmployeeResponse(
                emp.getId(),
                emp.getFullName(),
                emp.getEmail(),
                emp.getDepartment(),
                emp.getSalary(),
                emp.getCreatedAt(),
                emp.getUpdatedAt()
        );
    }
}