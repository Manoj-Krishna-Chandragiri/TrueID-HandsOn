package in.trueid.employeeapi.employeeapi.mapper;

import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeRequestDTO dto){
        Employee employee=new Employee();
        employee.setName(dto.getName());
        employee.setEmail((dto.getEmail()));
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        return employee;
    }

    public void updateEntityFromDto(EmployeeRequestDTO dto, Employee existing){
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        existing.setSalary(dto.getSalary());
    }

    public EmployeeResponseDTO toResponseDTO(Employee employee){
        return new EmployeeResponseDTO(
                employee.getEmpId(),employee.getName(), employee.getEmail(),
                employee.getDepartment(), employee.getSalary()
        );
    }

}
