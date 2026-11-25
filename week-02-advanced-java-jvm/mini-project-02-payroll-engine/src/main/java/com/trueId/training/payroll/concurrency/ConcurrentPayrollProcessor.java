package com.trueId.training.payroll.concurrency;

import com.trueId.training.payroll.domain.*;
import com.trueId.training.payroll.service.PayrollService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentPayrollProcessor {

    private final PayrollService service;

    public ConcurrentPayrollProcessor(PayrollService service) {
        this.service = service;
    }

    public List<PayrollResult> process(List<PayrollRequest> requests)
            throws InterruptedException, ExecutionException {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<PayrollResult>> futures = requests.stream()
                    .map(r -> executor.submit(() -> service.calculate(r)))
                    .toList();

            List<PayrollResult> results = new ArrayList<>();

            for (Future<PayrollResult> f : futures) {
                results.add(f.get());
            }

            return List.copyOf(results);
        }
    }
}