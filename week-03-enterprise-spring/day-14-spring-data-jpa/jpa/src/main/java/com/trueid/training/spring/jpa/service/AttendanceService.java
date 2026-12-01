package  com.trueid.training.spring.jpa.service;

import  com.trueid.training.spring.jpa.dto.MarkAttendanceRequest;
import  com.trueid.training.spring.jpa.entity.Attendance;
import  com.trueid.training.spring.jpa.entity.Employee;
import  com.trueid.training.spring.jpa.repository.AttendanceRepository;
import  com.trueid.training.spring.jpa.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public Attendance markAttendance(MarkAttendanceRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        Attendance attendance = new Attendance(request.date(), request.checkIn(),
                request.checkOut(), request.status());
        employee.addAttendance(attendance);
        return attendanceRepository.save(attendance);
    }
}
