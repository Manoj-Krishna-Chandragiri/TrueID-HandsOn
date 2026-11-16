package com.trueId.training.day06;

import java.lang.management.ManagementFactory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class Day06Lab {

    private static class LoadedClass {
        static {
            System.out.println("LoadedClass initialized");
        }
    }

    private static class Employee {
        private final int id;
        private final byte[] payload;

        Employee(int id, int sizeInKb) {
            this.id = id;
            this.payload = new byte[sizeInKb * 1024];
        }

        @Override
        public String toString() {
            return "Employee{id=" + id + ", payloadBytes=" + payload.length + "}";
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("\n--- 1. JVM and runtime information ---");
        Runtime runtime = Runtime.getRuntime();
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("VM name: " + System.getProperty("java.vm.name"));
        System.out.println("Available processors: " + runtime.availableProcessors());
        printMemory(runtime);

        System.out.println("\n--- 2. Stack frame and heap object demonstration ---");
        createEmployeeOnHeap(101);

        System.out.println("\n--- 3. String pool ---");
        String first = "java";
        String second = "java";
        String third = new String("java");
        System.out.println("first == second: " + (first == second));
        System.out.println("first == third: " + (first == third));
        System.out.println("first == third.intern(): " + (first == third.intern()));
        System.out.println("first.equals(third): " + first.equals(third));

        System.out.println("\n--- 4. Strong and weak references ---");
        Employee stronglyReachable = new Employee(201, 32);
        WeakReference<Employee> weakReference = new WeakReference<>(
                new Employee(202, 32)
        );
        System.out.println("Strong reference: " + stronglyReachable);
        System.out.println("Weak reference before GC request: " + weakReference.get());
        System.gc();
        Thread.sleep(200);
        System.out.println("Weak reference after GC request: " + weakReference.get());
        System.out.println("GC timing is not guaranteed; a null result is not guaranteed either.");

        System.out.println("\n--- 5. Reachability and a bounded retention example ---");
        List<Employee> retainedEmployees = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            retainedEmployees.add(new Employee(300 + i, 256));
        }
        System.out.println("Objects deliberately retained: " + retainedEmployees.size());
        System.out.println("They remain reachable because the list holds strong references.");
        retainedEmployees.clear();
        System.out.println("After clear(), the list no longer retains those employees.");

        System.out.println("\n--- 6. Class initialization ---");
        System.out.println("About to access LoadedClass");
        Class.forName(Day06Lab.class.getName() + "$LoadedClass");

        System.out.println("\n--- 7. Heap usage snapshot ---");
        printMemory(runtime);

        System.out.println("\n--- 8. Thread dump snapshot ---");
        ManagementFactory.getThreadMXBean().dumpAllThreads(false, false);
        for (var thread : ManagementFactory.getThreadMXBean().dumpAllThreads(false, false)) {
            System.out.println(thread.getThreadName() + " : " + thread.getThreadState());
        }

        System.out.println("\n--- 9. JVM arguments ---");
        System.out.println(ManagementFactory.getRuntimeMXBean().getInputArguments());
        System.out.println("Try running with: java -Xms64m -Xmx128m Day06Lab");
    }

    private static void createEmployeeOnHeap(int id) {
        Employee employee = new Employee(id, 16);
        System.out.println("Local reference points to: " + employee);
    }

    private static void printMemory(Runtime runtime) {
        long used = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Heap used: " + used / (1024 * 1024) + " MB");
        System.out.println("Heap committed: " + runtime.totalMemory() / (1024 * 1024) + " MB");
        System.out.println("Heap max: " + runtime.maxMemory() / (1024 * 1024) + " MB");
    }
}
