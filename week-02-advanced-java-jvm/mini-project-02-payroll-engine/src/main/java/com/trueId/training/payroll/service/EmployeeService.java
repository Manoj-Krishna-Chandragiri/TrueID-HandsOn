package com.trueId.training.payroll.service;

import com.trueId.training.payroll.domain.Employee;
import com.trueId.training.payroll.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void register(Employee e) {
        repository.save(e);
    }

    public List<Employee> all() {
        return repository.findAll();
    }
}