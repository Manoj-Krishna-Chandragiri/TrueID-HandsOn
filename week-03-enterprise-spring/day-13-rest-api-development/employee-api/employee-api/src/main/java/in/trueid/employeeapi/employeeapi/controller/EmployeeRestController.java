package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    private final EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping("/employee")
    public ResponseEntity<String> createEmployee(@Valid @RequestBody Employee employee) {
        String status = employeeService.create(employee);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @PutMapping("/employee/{empId}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable Integer empId,
            @Valid @RequestBody Employee employee
    ) {
        String status = employeeService.update(empId, employee);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @GetMapping("/employee/{empId}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Integer empId){
        Employee employee=employeeService.getById(empId);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @GetMapping("/employees")
    public ResponseEntity<Page<Employee>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "empId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        Page<Employee> employees=employeeService.getEmployees(page, size, sortBy, direction);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @DeleteMapping("/employee/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer empId){
        String status=employeeService.deleteById(empId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }
}
