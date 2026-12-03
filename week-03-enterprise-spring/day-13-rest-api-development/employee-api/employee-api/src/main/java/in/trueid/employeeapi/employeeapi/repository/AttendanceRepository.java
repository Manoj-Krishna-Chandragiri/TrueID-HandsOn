package in.trueid.employeeapi.employeeapi.repository;

import in.trueid.employeeapi.employeeapi.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    List<Attendance> findByEmployee_EmpIdOrderByAttendanceDateDesc(Integer empId);
    boolean existsByEmployee_EmpIdAndAttendanceDate(Integer empId, LocalDate attendanceDate);
}
