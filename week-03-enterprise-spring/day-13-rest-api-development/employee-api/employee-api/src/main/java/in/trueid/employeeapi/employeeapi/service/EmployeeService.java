package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.entity.Employee;
import org.springframework.data.domain.Page;

public interface EmployeeService {
    String create(Employee employee);
    String update(Integer empId, Employee employee);
    Employee getById(Integer empId);
    Page<Employee> getEmployees(int page, int size, String sortBy, String direction);
    String deleteById(Integer empId);
}
