package  com.trueid.training.spring.jpa.repository;

import  com.trueid.training.spring.jpa.entity.Employee;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>,
        JpaSpecificationExecutor<Employee> {

    Optional<Employee> findByEmailIgnoreCase(String email);

    @Query("select e from Employee e join fetch e.department where e.id = :id")
    Optional<Employee> findByIdWithDepartment(@Param("id") Long id);

    @Query("select e from Employee e where e.salary >= :minimum order by e.salary desc")
    Page<Employee> findWithMinimumSalary(@Param("minimum") BigDecimal minimum, Pageable pageable);

    @Query(value = "select * from employees where department_id = :departmentId",
            nativeQuery = true)
    List<Employee> findByDepartmentNative(@Param("departmentId") Long departmentId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from Employee e where e.id = :id")
    Optional<Employee> findByIdForUpdate(@Param("id") Long id);

    @EntityGraph(attributePaths = {"department", "profile"})
    @Query("select e from Employee e where e.id = :id")
    Optional<Employee> findDetailsById(@Param("id") Long id);
}
