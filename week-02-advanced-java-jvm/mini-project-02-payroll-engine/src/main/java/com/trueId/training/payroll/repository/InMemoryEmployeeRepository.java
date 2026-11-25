package com.trueId.training.payroll.repository;

import com.trueId.training.payroll.domain.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryEmployeeRepository implements EmployeeRepository {

    private final Map<String, Employee> employees = new ConcurrentHashMap<>();

    public Optional<Employee> findById(String id) {
        return Optional.ofNullable(employees.get(id));
    }

    public List<Employee> findAll() {
        return employees.values()
                .stream()
                .sorted(Comparator.comparing(Employee::id))
                .toList();
    }

    public void save(Employee employee) {
        employees.put(employee.id(), employee);
    }
}