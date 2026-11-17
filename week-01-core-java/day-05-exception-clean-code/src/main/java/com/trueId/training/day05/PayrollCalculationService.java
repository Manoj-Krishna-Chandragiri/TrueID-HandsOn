package com.trueId.training.day05;

import com.trueId.training.shared.EmployeeRecord;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PayrollCalculationService {
    private static final Logger LOGGER=Logger.getLogger(PayrollCalculationService.class.getName());

    public double calculateMonthlyPayroll(Collection<EmployeeRecord> employees) {
        try {
            return employees.stream().peek(EmployeeValidationRules::validate).mapToDouble(EmployeeRecord::monthlySalary).sum();
        } catch(EmployeeValidationException exception) {
            LOGGER.log(Level.WARNING,"Payroll validation failed",exception);
            throw new PayrollCalculationException("Payroll could not be calculated",exception);
        }
    }
}
