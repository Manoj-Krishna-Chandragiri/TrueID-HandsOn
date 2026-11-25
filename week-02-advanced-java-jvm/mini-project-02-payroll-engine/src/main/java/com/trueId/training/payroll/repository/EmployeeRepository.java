package com.trueId.training.payroll.repository;

import com.trueId.training.payroll.domain.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    Optional<Employee> findById(String id);

    List<Employee> findAll();

    void save(Employee employee);
}