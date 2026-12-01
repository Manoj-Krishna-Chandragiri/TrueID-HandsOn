package  com.trueid.training.spring.jpa.repository;

import  com.trueid.training.spring.jpa.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByEmployeeIdAndDateBetween(Long employeeId, LocalDate from, LocalDate to);

    @Query("select a from Attendance a join fetch a.employee where a.date = :date")
    List<Attendance> findAllByDateWithEmployee(@Param("date") LocalDate date);

    @Query(value = """
            select e.id, e.name, count(a.id) as present_days
            from employees e
            left join attendance a on a.employee_id = e.id
                and a.attendance_date between :fromDate and :toDate
                and a.status = 'PRESENT'
            group by e.id, e.name
            """, nativeQuery = true)
    List<Object[]> countPresentDays(@Param("fromDate") LocalDate fromDate,
                                    @Param("toDate") LocalDate toDate);
}
