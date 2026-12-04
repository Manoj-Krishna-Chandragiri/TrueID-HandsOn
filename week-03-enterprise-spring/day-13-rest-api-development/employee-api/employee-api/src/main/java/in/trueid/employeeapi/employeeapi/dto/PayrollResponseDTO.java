package in.trueid.employeeapi.employeeapi.dto;

public record PayrollResponseDTO(
   Integer empId,
   String employeeName,
   String department,
   int year,
   int month,
   Double baseSalary,
   long approvedLeaveDays,
   long presentDays,
   Double deductionAmount,
   Double netPay
) {}
