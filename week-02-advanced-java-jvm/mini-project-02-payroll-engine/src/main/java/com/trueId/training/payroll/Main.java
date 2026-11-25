package com.trueId.training.payroll;

import com.trueId.training.payroll.concurrency.ConcurrentPayrollProcessor;
import com.trueId.training.payroll.domain.*;
import com.trueId.training.payroll.factory.PayrollStrategyFactory;
import com.trueId.training.payroll.observer.*;
import com.trueId.training.payroll.repository.*;
import com.trueId.training.payroll.service.*;
import com.trueId.training.payroll.validation.*;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        EmployeeRepository repository = new InMemoryEmployeeRepository();

        repository.save(
                new Employee("E101", "Anita", "PERMANENT", new BigDecimal("70000"))
        );

        repository.save(
                new Employee("E102", "Rahul", "CONTRACT", new BigDecimal("50000"))
        );

        PayrollValidationHandler validation = new EmployeeValidationHandler();

        validation.linkWith(new SalaryValidationHandler())
                .linkWith(new DeductionValidationHandler());

        PayrollService payroll = new PayrollService(
                new PayrollStrategyFactory(),
                validation,
                List.of(
                        new PayrollAuditObserver(),
                        new PayrollNotificationObserver()
                )
        );

        List<PayrollRequest> requests = repository.findAll()
                .stream()
                .map(e -> new PayrollRequest(
                        e,
                        TaxRegime.NEW,
                        new BigDecimal("1000")
                ))
                .toList();

        ConcurrentPayrollProcessor processor =
                new ConcurrentPayrollProcessor(payroll);

        processor.process(requests)
                .forEach(System.out::println);
    }
}