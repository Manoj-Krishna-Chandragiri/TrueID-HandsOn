package in.trueid.employeeapi.employeeapi.repository;

import in.trueid.employeeapi.employeeapi.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    Optional<Department> findByNameIgnoreCase(String name);
}