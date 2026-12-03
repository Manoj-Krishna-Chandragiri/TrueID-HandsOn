    package in.trueid.employeeapi.employeeapi.repository;

import in.trueid.employeeapi.employeeapi.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Page<Employee> findByDepartment_NameIgnoreCase(String departmentName, Pageable pageable);

    Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Employee> findByDepartment_NameIgnoreCaseAndNameContainingIgnoreCase(
            String departmentName,
            String name,
            Pageable pageable
    );

    @Query(value = "SELECT e FROM Employee e JOIN FETCH e.department WHERE LOWER(e.department.name)=LOWER(:department) AND e.salary>=:minSalary",
            countQuery = "SELECT COUNT(e) FROM Employee e WHERE LOWER(e.department)=LOWER(:department) AND e.salary>=:minSalary"
    )
    Page<Employee> findHighEarnersWithDepartment(
            @Param("department") String department,
            @Param("minSalary") Double minSalary,
            Pageable pageable
    );

    @Query("SELECT e FROM Employee e WHERE LOWER(e.department.name) = LOWER(:department) AND e.salary >= :minSalary")
    Page<Employee> findByDepartmentAndMinSalary(
            @Param("department") String department,
            @Param("minSalary") Double minSalary,
            Pageable pageable
    );

    @Query("SELECT e FROM Employee e WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Employee> searchByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}