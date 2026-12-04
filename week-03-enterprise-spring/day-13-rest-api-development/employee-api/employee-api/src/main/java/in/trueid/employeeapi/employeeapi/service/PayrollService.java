package in.trueid.employeeapi.employeeapi.service;

import in.trueid.employeeapi.employeeapi.dto.PayrollResponseDTO;

public interface PayrollService {
    PayrollResponseDTO calculateMonthlyPayroll(Integer empId, int year, int month);
}
