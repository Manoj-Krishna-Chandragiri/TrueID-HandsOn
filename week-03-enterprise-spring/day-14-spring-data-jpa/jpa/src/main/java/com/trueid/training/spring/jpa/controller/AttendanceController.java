package  com.trueid.training.spring.jpa.controller;

import  com.trueid.training.spring.jpa.dto.MarkAttendanceRequest;
import  com.trueid.training.spring.jpa.entity.Attendance;
import  com.trueid.training.spring.jpa.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public Attendance mark(@RequestBody MarkAttendanceRequest request) {
        return attendanceService.markAttendance(request);
    }
}
