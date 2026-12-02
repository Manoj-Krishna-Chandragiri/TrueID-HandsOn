package in.trueid.employeeapi.employeeapi.mapper;

import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Department;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequestDTO dto, Department department) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(department);
        employee.setSalary(dto.getSalary());
        return employee;
    }

    public void updateEntityFromDto(EmployeeRequestDTO dto, Department department, Employee employee) {
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(department);
        employee.setSalary(dto.getSalary());
    }

    public EmployeeResponseDTO toResponseDTO(Employee employee) {
        String deptName = null;
        if (employee.getDepartment() != null) {
            try {
                deptName = employee.getDepartment().getName();
            } catch (jakarta.persistence.EntityNotFoundException ex) {
                deptName = null;
            }
        }

        return new EmployeeResponseDTO(
                employee.getEmpId(),
                employee.getName(),
                employee.getEmail(),
                deptName,
                employee.getSalary()
        );
    }
}