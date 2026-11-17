package com.trueId.training.day07;

import java.util.concurrent.*;

public class ConcurrencyConceptsDemo {

    private static final BlockingQueue<Integer> queue=new ArrayBlockingQueue<>(5);
    private static volatile boolean running=true;

    public static void main(String[] args) throws InterruptedException {

        threadLifecycleDemo();
        runnableDemo();
        producerConsumerDemo();
    }

    private static void threadLifecycleDemo() throws InterruptedException {

        System.out.println("\n========== THREAD LIFECYCLE ==========");

        Thread thread=new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("Before start: "+thread.getState());

        thread.start();

        System.out.println("After start: "+thread.getState());

        thread.join();

        System.out.println("After completion: "+thread.getState());
    }

    private static void runnableDemo() throws InterruptedException {

        System.out.println("\n========== RUNNABLE DEMO ==========");

        Runnable payrollTask=() ->
                System.out.println("Payroll executed by "+Thread.currentThread().getName());

        Thread thread=new Thread(payrollTask);
        thread.start();
        thread.join();
    }

    private static void producerConsumerDemo() throws InterruptedException {

        System.out.println("\n========== PRODUCER CONSUMER ==========");

        running=true;

        Thread producer=new Thread(() -> {
            try {
                for(int i=1;i<=5;i++) {
                    queue.put(i);
                    System.out.println("Produced employee ID: "+i);
                }

                queue.put(-1);

            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer=new Thread(() -> {
            try {
                while(running) {
                    int employeeId=queue.take();

                    if(employeeId==-1) {
                        running=false;
                        break;
                    }

                    System.out.println("Processing employee ID: "+employeeId);
                }
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Producer-consumer completed");
    }
}