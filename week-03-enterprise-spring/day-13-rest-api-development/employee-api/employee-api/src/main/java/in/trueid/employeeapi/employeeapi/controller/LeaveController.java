package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.dto.LeaveApplyRequestDTO;
import in.trueid.employeeapi.employeeapi.dto.LeaveResponseDTO;
import in.trueid.employeeapi.employeeapi.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping("/api/employees/{empId}/leaves")
    public ResponseEntity<LeaveResponseDTO> applyLeave(
            @PathVariable Integer empId,
            @Valid @RequestBody LeaveApplyRequestDTO requestDTO
    ) {
        LeaveResponseDTO created = leaveService.applyLeave(empId, requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/api/employees/{empId}/leaves")
    public ResponseEntity<List<LeaveResponseDTO>> getLeavesByEmployee(@PathVariable Integer empId) {
        return ResponseEntity.ok(leaveService.getLeavesByEmployee(empId));
    }

    @GetMapping("/api/leaves")
    public ResponseEntity<List<LeaveResponseDTO>> getLeavesByStatus(
            @RequestParam(defaultValue = "PENDING") String status
    ) {
        return ResponseEntity.ok(leaveService.getLeavesByStatus(status));
    }

    @PutMapping("/api/leaves/{leaveId}/approve")
    public ResponseEntity<LeaveResponseDTO> approveLeave(@PathVariable Integer leaveId) {
        return ResponseEntity.ok(leaveService.approveLeave(leaveId));
    }

    @PutMapping("/api/leaves/{leaveId}/reject")
    public ResponseEntity<LeaveResponseDTO> rejectLeave(@PathVariable Integer leaveId) {
        return ResponseEntity.ok(leaveService.rejectLeave(leaveId));
    }
}