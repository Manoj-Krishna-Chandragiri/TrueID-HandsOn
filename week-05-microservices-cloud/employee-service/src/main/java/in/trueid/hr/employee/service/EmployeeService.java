package in.trueid.hr.employee.service;

import in.trueid.hr.employee.dto.EmployeeRequest;
import in.trueid.hr.employee.entity.Employee;
import in.trueid.hr.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public Employee createEmployee(EmployeeRequest request){
        if ( employeeRepository.existsByEmail(request.getEmail()) ){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Employee already exists with email: " + request.getEmail());
        }
        String resolvedStatus = (request.getStatus() == null || request.getStatus().isBlank())
                ? "ACTIVE"
                : request.getStatus();

        Employee employee = Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .department(request.getDepartment())
                .salary(request.getSalary())
                .status(resolvedStatus)
                .build();

        return employeeRepository.save(employee);
    }

    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee updateEmployee(Long id, EmployeeRequest request){
        Employee existing=getEmployeeById(id);

        if (!existing.getEmail().equalsIgnoreCase(request.getEmail()) && employeeRepository.existsByEmail(request.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Employee already exists with email: " + request.getEmail());
        }

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setSalary(request.getSalary());
        existing.setDepartment(request.getDepartment());
        if (request.getStatus()!=null && !request.getStatus().isBlank()){
            existing.setStatus(request.getStatus());
        }
        return employeeRepository.save(existing);
    }

    public void deleteEmployee(Long id){
        Employee existing=getEmployeeById(id);
        employeeRepository.delete(existing);
    }
}
