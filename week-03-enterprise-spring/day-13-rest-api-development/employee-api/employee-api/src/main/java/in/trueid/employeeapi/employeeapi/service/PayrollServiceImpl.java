package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.PayrollResponseDTO;
import in.trueid.employeeapi.employeeapi.entity.Employee;
import in.trueid.employeeapi.employeeapi.entity.LeaveRequest;
import in.trueid.employeeapi.employeeapi.entity.LeaveStatus;
import in.trueid.employeeapi.employeeapi.exception.EmployeeNotFoundException;
import in.trueid.employeeapi.employeeapi.repository.AttendanceRepository;
import in.trueid.employeeapi.employeeapi.repository.EmployeeRepository;
import in.trueid.employeeapi.employeeapi.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PayrollServiceImpl implements PayrollService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final AttendanceRepository attendanceRepository;

    public PayrollServiceImpl(
            EmployeeRepository employeeRepository,
            LeaveRequestRepository leaveRequestRepository,
            AttendanceRepository attendanceRepository
    ) {
        this.employeeRepository=employeeRepository;
        this.leaveRequestRepository=leaveRequestRepository;
        this.attendanceRepository=attendanceRepository;
    }

    @Override
    public PayrollResponseDTO calculateMonthlyPayroll(Integer empId, int year, int month) {
        if (month<1 || month>12 || year<=0) {
            throw new IllegalArgumentException("Invalid year or month for payroll calculation");
        }
        Employee employee=employeeRepository.findById(empId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+empId));
        LocalDate monthStart=LocalDate.of(year, month, 1);
        LocalDate monthEnd=monthStart.withDayOfMonth(monthStart.lengthOfMonth());
        int totalDaysInMonth=monthStart.lengthOfMonth();

        List<LeaveRequest> empLeaves=leaveRequestRepository.findByEmployee_EmpIdOrderByStartDateDesc(empId);
        long approvedLeaveDays=empLeaves.stream()
                .filter(leave -> leave.getStatus() == LeaveStatus.APPROVED)
                .mapToLong(leave -> overlappingDays(leave.getStartDate(), leave.getEndDate(), monthStart, monthEnd))
                .sum();

        long presentDays=attendanceRepository.findByEmployee_EmpIdOrderByAttendanceDateDesc(empId).stream()
                .filter(att -> !att.getAttendanceDate().isBefore(monthStart) && !att.getAttendanceDate().isAfter(monthEnd))
                .filter(att -> "PRESENT".equalsIgnoreCase(att.getStatus()))
                .count();
        double baseSalary=employee.getSalary() != null ? employee.getSalary() : 0.0;
        double dailyRate=baseSalary/totalDaysInMonth;
        double deductionAmount=roundTwoDecimals(approvedLeaveDays*dailyRate);
        double netPay=Math.max(0.0, roundTwoDecimals(baseSalary-deductionAmount));

        String departmentName=employee.getDepartment() != null
                ? employee.getDepartment().getName()
                : "Unassigned";

        return new PayrollResponseDTO(
                employee.getEmpId(),
                employee.getName(),
                departmentName,
                year,
                month,
                roundTwoDecimals(baseSalary),
                approvedLeaveDays,
                presentDays,
                deductionAmount,
                netPay
        );
    }

    private long overlappingDays(LocalDate start, LocalDate end, LocalDate monthStart, LocalDate monthEnd) {
        LocalDate effectiveStart=start.isAfter(monthStart) ? start : monthStart;
        LocalDate effectiveEnd=end.isBefore(monthEnd) ? end : monthEnd;
        if (effectiveEnd.isBefore(effectiveStart)) {
            return 0L;
        }
        return ChronoUnit.DAYS.between(effectiveStart, effectiveEnd)+1;
    }

    private double roundTwoDecimals(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}