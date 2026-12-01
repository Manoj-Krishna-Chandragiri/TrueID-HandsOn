package  com.trueid.training.spring.jpa.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class EmployeeJdbcDao {
    private final JdbcTemplate jdbcTemplate;

    public EmployeeJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<EmployeeRow> findByDepartment(Long departmentId) {
        String sql = """
                select id, name, email, salary
                from employees
                where department_id = ?
                order by name
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new EmployeeRow(rs.getLong("id"), rs.getString("name"),
                        rs.getString("email"), rs.getBigDecimal("salary")),
                departmentId);
    }

    public int updateSalary(Long employeeId, BigDecimal salary) {
        return jdbcTemplate.update(
                "update employees set salary = ? where id = ?", salary, employeeId);
    }

    public record EmployeeRow(Long id, String name, String email, BigDecimal salary) {}
}
