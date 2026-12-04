package in.trueid.employeeapi.employeeapi.repository;

import in.trueid.employeeapi.employeeapi.entity.LeaveRequest;
import in.trueid.employeeapi.employeeapi.entity.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {

    List<LeaveRequest> findByEmployee_EmpIdOrderByStartDateDesc(Integer empId);
    List<LeaveRequest> findByStatusOrderByStartDateAsc(LeaveStatus status);

}
