package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import lombok.Data;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    @Override
    public String create(Employee employee) {
        employee.setEmpId(null);
        employeeRepository.save(employee);
        return "CREATED";
    }

    @Override
    public String update(Integer empId, Employee employee) {
        Employee existing = employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + empId));

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());

        employeeRepository.save(existing);
        return "UPDATED";
    }

    @Override
    public Employee getById(Integer empId){
        Optional<Employee> optionalEmployee= employeeRepository.findById(empId);
        return optionalEmployee.orElseThrow(()->new EmployeeNotFoundException("Employee Not Found with id: "+empId));
    }

    @Override
    public Page<Employee> getEmployees(int page, int size, String sortBy, String direction){
        Sort sort=direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        Pageable pageable= PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageable);
    }

    @Override
    public String deleteById(Integer empId){
        if (!employeeRepository.existsById(empId)){
            throw new EmployeeNotFoundException("Employee not found with id: "+empId);
        }
        employeeRepository.deleteById(empId);
        return "DELETED";
    }

}
