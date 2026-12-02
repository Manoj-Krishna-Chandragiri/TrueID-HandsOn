package in.trueid.employeeapi.employeeapi.repository;

import in.trueid.employeeapi.employeeapi.dto.EmployeeResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.web.PageableArgumentResolver;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);
    Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Employee> findByDepartmentIgnoreCaseAndNameContainingIgnoreCase(String department, String name, Pageable pageable);
}
