package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.dto.AttendanceRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.AttendanceResponseDTO;
import in.trueid.employeeapi.employeeapi.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees/{empId}/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ResponseEntity<AttendanceResponseDTO> markAttendance(
            @PathVariable Integer empId,
            @Valid @RequestBody AttendanceRequestDTO requestDTO
    ) {
        AttendanceResponseDTO response = attendanceService.markAttendance(empId, requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AttendanceResponseDTO>> getAttendance(@PathVariable Integer empId) {
        return ResponseEntity.ok(attendanceService.getAttendanceByEmployee(empId));
    }
}
