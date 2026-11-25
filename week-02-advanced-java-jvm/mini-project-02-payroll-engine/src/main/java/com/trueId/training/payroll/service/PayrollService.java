package com.trueId.training.payroll.service;

import com.trueId.training.payroll.builder.PayrollResultBuilder;
import com.trueId.training.payroll.domain.*;
import com.trueId.training.payroll.factory.PayrollStrategyFactory;
import com.trueId.training.payroll.observer.PayrollObserver;
import com.trueId.training.payroll.strategy.*;
import com.trueId.training.payroll.validation.*;

import java.math.BigDecimal;
import java.util.List;

public class PayrollService {

    private final PayrollStrategyFactory factory;
    private final PayrollValidationHandler validator;
    private final List<PayrollObserver> observers;

    public PayrollService(
            PayrollStrategyFactory factory,
            PayrollValidationHandler validator,
            List<PayrollObserver> observers
    ) {
        this.factory = factory;
        this.validator = validator;
        this.observers = List.copyOf(observers);
    }

    public PayrollResult calculate(PayrollRequest request) {

        validator.validate(request);

        SalaryCalculationStrategy salary =
                factory.salaryFor(request.employee());

        TaxCalculationStrategy tax =
                factory.taxFor(request.taxRegime());

        BigDecimal gross = salary.grossPay(request.employee());

        BigDecimal taxAmount = tax.calculate(gross);

        BigDecimal deductions = request.extraDeduction();

        PayrollResult result = new PayrollResultBuilder()
                .employee(request.employee().id(), request.employee().name())
                .gross(gross)
                .tax(taxAmount)
                .deductions(deductions)
                .build();

        observers.forEach(o -> o.onPayrollCompleted(result));

        return result;
    }
}