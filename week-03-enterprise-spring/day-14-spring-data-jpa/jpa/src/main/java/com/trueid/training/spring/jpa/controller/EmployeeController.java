package  com.trueid.training.spring.jpa.controller;

import  com.trueid.training.spring.jpa.dto.CreateEmployeeRequest;
import  com.trueid.training.spring.jpa.entity.Employee;
import  com.trueid.training.spring.jpa.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public Employee create(@RequestBody CreateEmployeeRequest request) {
        return employeeService.create(request);
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getDetails(id);
    }

    @GetMapping
    public Page<Employee> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) BigDecimal minimumSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return employeeService.search(name, departmentId, minimumSalary,
                PageRequest.of(page, size));
    }
}
