package  com.trueid.training.spring.jpa.specification;

import  com.trueid.training.spring.jpa.entity.Employee;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public final class EmployeeSpecifications {
    private EmployeeSpecifications() {}

    public static Specification<Employee> nameContains(String name) {
        return (root, query, cb) -> name == null || name.isBlank()
                ? cb.conjunction()
                : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Employee> departmentIdEquals(Long departmentId) {
        return (root, query, cb) -> departmentId == null
                ? cb.conjunction()
                : cb.equal(root.get("department").get("id"), departmentId);
    }

    public static Specification<Employee> salaryAtLeast(BigDecimal minimumSalary) {
        return (root, query, cb) -> minimumSalary == null
                ? cb.conjunction()
                : cb.greaterThanOrEqualTo(root.get("salary"), minimumSalary);
    }
}
