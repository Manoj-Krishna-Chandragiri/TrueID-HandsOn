package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.EmployeeRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import org.springframework.data.domain.Page;

public interface EmployeeService {
    EmployeeResponseDTO create(EmployeeRequestDTO requestDTO);
    EmployeeResponseDTO update(Integer empId, EmployeeRequestDTO requestDTO);
    EmployeeResponseDTO getById(Integer empId);
    Page<EmployeeResponseDTO> getEmployees(int page, int size, String sortBy, String direction);
    String deleteById(Integer empId);
    Page<EmployeeResponseDTO> searchEmployees(String department, String name, int page, int size, String sortBy, String direction);
    Page<EmployeeResponseDTO> findHighEarnersInDepartment(String department, Double minSalary, int page, int size, String sortBy, String direction);
}