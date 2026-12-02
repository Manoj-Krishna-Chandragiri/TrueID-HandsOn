package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/employee")
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeRequestDTO requestDTO) {
        EmployeeResponseDTO created = employeeService.create(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/employee/{empId}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Integer empId,
            @Valid @RequestBody EmployeeRequestDTO requestDTO
    ) {
        EmployeeResponseDTO updated = employeeService.update(empId, requestDTO);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @GetMapping("/employee/{empId}")
    public ResponseEntity<EmployeeResponseDTO> getEmployee(@PathVariable Integer empId) {
        EmployeeResponseDTO employee = employeeService.getById(empId);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @GetMapping("/employees")
    public ResponseEntity<Page<EmployeeResponseDTO>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "empId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Page<EmployeeResponseDTO> employees = employeeService.getEmployees(page, size, sortBy, direction);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/employees/search")
    public ResponseEntity<Page<EmployeeResponseDTO>> searchEmployees(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "empId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        Page<EmployeeResponseDTO> employees = employeeService.searchEmployees(department, name, page, size, sortBy, direction);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/employees/high-earners")
    public ResponseEntity<Page<EmployeeResponseDTO>> getHighEarners(
            @RequestParam String department,
            @RequestParam Double minSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "salary") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        Page<EmployeeResponseDTO> result = employeeService.findHighEarnersInDepartment(
                department, minSalary, page, size, sortBy, direction
        );
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @DeleteMapping("/employee/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer empId) {
        String status = employeeService.deleteById(empId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }
}