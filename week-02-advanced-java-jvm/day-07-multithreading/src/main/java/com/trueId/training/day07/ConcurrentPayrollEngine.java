package com.trueId.training.day07;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class ConcurrentPayrollEngine implements AutoCloseable {

    private final ExecutorService executor=Executors.newFixedThreadPool(4);
    private final Map<Integer,PayrollResult> results=new ConcurrentHashMap<>();
    private final AtomicInteger processed=new AtomicInteger();
    private final AtomicInteger failed=new AtomicInteger();
    private final ReentrantLock payrollLock=new ReentrantLock();
    private BigDecimal totalGross=BigDecimal.ZERO;
    private BigDecimal totalTax=BigDecimal.ZERO;
    private BigDecimal totalNet=BigDecimal.ZERO;
    private volatile boolean running=true;

    public CompletableFuture<PayrollSummary> processPayroll(List<PayrollEmployee> employees) {
        return CompletableFuture.supplyAsync(() -> {
            if(!running) throw new IllegalStateException("Payroll engine is stopped");
            List<Callable<PayrollResult>> tasks=employees.stream()
                    .<Callable<PayrollResult>>map(employee -> () -> calculatePayroll(employee))
                    .toList();
            try {
                List<Future<PayrollResult>> futures=executor.invokeAll(tasks);
                for(Future<PayrollResult> future:futures) {
                    try {
                        PayrollResult result=future.get();
                        results.put(result.employee().id(),result);
                        updateTotals(result);
                        processed.incrementAndGet();
                        System.out.println("Processed "+result.employee().name() +" by "+result.threadName());

                    } catch(ExecutionException e) {
                        incrementFailed();
                        System.out.println("Payroll failed: "+e.getCause().getMessage());
                    }
                }

                return createSummary();

            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new CompletionException(e);
            }

        },executor);
    }

    private PayrollResult calculatePayroll(PayrollEmployee employee) throws InterruptedException {

        Thread.sleep(500);

        BigDecimal gross=employee.monthlySalary();

        BigDecimal tax=gross.multiply(new BigDecimal("0.10"))
                .setScale(2,RoundingMode.HALF_UP);

        BigDecimal net=gross.subtract(tax);

        return new PayrollResult(
                employee,
                gross,
                tax,
                net,
                Thread.currentThread().getName()
        );
    }

    private void updateTotals(PayrollResult result) {

        payrollLock.lock();

        try {
            totalGross=totalGross.add(result.grossSalary());
            totalTax=totalTax.add(result.tax());
            totalNet=totalNet.add(result.netSalary());
        } finally {
            payrollLock.unlock();
        }
    }

    private synchronized void incrementFailed() {
        failed.incrementAndGet();
    }

    private PayrollSummary createSummary() {

        payrollLock.lock();

        try {
            return new PayrollSummary(
                    results.size(),
                    processed.get(),
                    failed.get(),
                    totalGross,
                    totalTax,
                    totalNet
            );
        } finally {
            payrollLock.unlock();
        }
    }

    public Map<Integer,PayrollResult> getResults() {
        return Map.copyOf(results);
    }

    public void stopProcessing() {
        running=false;
    }

    @Override
    public void close() {
        running=false;
        executor.shutdown();

        try {
            if(!executor.awaitTermination(10,TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch(InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public record PayrollSummary(
            int totalEmployees,
            int successful,
            int failed,
            BigDecimal totalGross,
            BigDecimal totalTax,
            BigDecimal totalNet
    ) {
    }
}