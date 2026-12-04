package in.trueid.employeeapi.employeeapi.controller;

import in.trueid.employeeapi.employeeapi.dto.PayrollResponseDTO;
import in.trueid.employeeapi.employeeapi.service.PayrollService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService){
        this.payrollService=payrollService;
    }

    @GetMapping("/{empId}")
    public ResponseEntity<PayrollResponseDTO> calculateMonthlyPayroll(
            @PathVariable Integer empId,
            @RequestParam int year,
            @RequestParam int month
    ){
        return ResponseEntity.ok(payrollService.calculateMonthlyPayroll(empId,year, month));
    }
}
