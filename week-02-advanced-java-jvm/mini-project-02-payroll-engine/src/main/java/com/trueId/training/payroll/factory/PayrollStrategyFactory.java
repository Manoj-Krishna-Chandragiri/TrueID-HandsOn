package com.trueId.training.payroll.factory;

import com.trueId.training.payroll.domain.*;
import com.trueId.training.payroll.strategy.*;

public class PayrollStrategyFactory {

    public SalaryCalculationStrategy salaryFor(Employee e) {
        return switch (e.employmentType().toUpperCase()) {
            case "PERMANENT" -> new PermanentSalaryStrategy();
            case "CONTRACT" -> new ContractSalaryStrategy();
            default -> throw new IllegalArgumentException(
                    "Unsupported employment type: " + e.employmentType()
            );
        };
    }

    public TaxCalculationStrategy taxFor(TaxRegime regime) {
        return switch (regime) {
            case OLD -> new OldTaxRegimeStrategy();
            case NEW -> new NewTaxRegimeStrategy();
        };
    }
}