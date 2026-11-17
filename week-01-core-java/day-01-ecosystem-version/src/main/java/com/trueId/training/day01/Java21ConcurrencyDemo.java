package com.trueId.training.day01;

import java.util.List;
import java.util.concurrent.Executors;

public class Java21ConcurrencyDemo {
    public static void main(String[] args) throws InterruptedException {
        List<String> tasks=List.of("Payroll", "Reports", "Notifications");
        System.out.println("First task: "+tasks.getFirst());
        System.out.println("Last task: "+tasks.getLast());

        try(var executor=Executors.newVirtualThreadPerTaskExecutor()) {
            for(String task:tasks) {
                executor.submit(() -> System.out.println(Thread.currentThread()+" -> "+task));
            }
        }
    }
}
