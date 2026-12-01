package  com.trueid.training.spring.jpa.service;

import  com.trueid.training.spring.jpa.dto.CreateEmployeeRequest;
import  com.trueid.training.spring.jpa.entity.*;
import  com.trueid.training.spring.jpa.repository.*;
import  com.trueid.training.spring.jpa.specification.EmployeeSpecifications;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeAuditService auditService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository,
                           EmployeeAuditService auditService) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.auditService = auditService;
    }

    @Transactional
    public Employee create(CreateEmployeeRequest request) {
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        Employee employee = new Employee(request.name(), request.email(),
                request.salary(), request.joiningDate());
        department.addEmployee(employee);

        Employee saved = employeeRepository.save(employee);
        auditService.record("Created employee " + saved.getId());
        return saved;
    }

    @Transactional(readOnly = true)
    public Page<Employee> search(String name, Long departmentId,
                                 java.math.BigDecimal minimumSalary, Pageable pageable) {
        return employeeRepository.findAll(
                EmployeeSpecifications.nameContains(name)
                        .and(EmployeeSpecifications.departmentIdEquals(departmentId))
                        .and(EmployeeSpecifications.salaryAtLeast(minimumSalary)),
                pageable);
    }

    @Transactional(readOnly = true)
    public Employee getDetails(Long id) {
        return employeeRepository.findDetailsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    }

    @Transactional
    public void changeSalaryWithOptimisticLock(Long employeeId,
                                               java.math.BigDecimal newSalary) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        employee.setSalary(newSalary);
        // @Version detects concurrent updates when the persistence context flushes.
    }

    @Transactional
    public void changeSalaryWithPessimisticLock(Long employeeId,
                                                java.math.BigDecimal newSalary) {
        Employee employee = employeeRepository.findByIdForUpdate(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        employee.setSalary(newSalary);
    }

    @Transactional(readOnly = true)
    public List<Employee> listByDepartmentNative(Long departmentId) {
        return employeeRepository.findByDepartmentNative(departmentId);
    }
}
