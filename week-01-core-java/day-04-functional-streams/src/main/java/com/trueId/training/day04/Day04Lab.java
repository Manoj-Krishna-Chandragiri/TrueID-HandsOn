package com.trueId.training.day04;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class Day04Lab {

    record Employee(int id, String name, String department, BigDecimal salary, List<String> skills) {}

    @FunctionalInterface
    interface EmployeeBonus {
        BigDecimal calculate(Employee employee);
    }

    @FunctionalInterface
    interface PrintNum {
        void print(int number);
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(1, "John", "IT", new BigDecimal("75000"), List.of("Java", "Spring", "SQL")),
                new Employee(2, "David", "HR", new BigDecimal("45000"), List.of("Hiring", "Excel")),
                new Employee(3, "Smith", "IT", new BigDecimal("90000"), List.of("Java", "AWS")),
                new Employee(4, "Mary", "Finance", new BigDecimal("60000"), List.of("Excel", "Accounting")),
                new Employee(5, "Peter", "HR", new BigDecimal("50000"), List.of("Hiring", "Payroll")),
                new Employee(6, "Steve", "IT", new BigDecimal("85000"), List.of("Java", "Docker")),
                new Employee(7, "Alice", "Finance", new BigDecimal("70000"), List.of("Accounting", "SQL")),
                new Employee(8, "Robert", "Sales", new BigDecimal("40000"), List.of("CRM", "Communication")),
                new Employee(9, "James", "Sales", new BigDecimal("55000"), List.of("CRM", "Negotiation")),
                new Employee(10, "Emma", "Finance", new BigDecimal("95000"), List.of("Accounting", "Excel"))
        ));

        System.out.println("\n--- 1. Lambdas and functional interfaces ---");
        Runnable task = () -> System.out.println("Hello Java");
        Consumer<String> greeting = name -> System.out.println("Hello " + name);
        Function<Integer, Integer> square = number -> number * number;
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        Predicate<Integer> isAdult = age -> age >= 18;
        BiPredicate<String, String> comesAfter = (first, second) -> first.compareTo(second) > 0;
        Supplier<String> referenceId = () -> "PAY-" + UUID.randomUUID();

        task.run();
        greeting.accept("Manoj");
        System.out.println("Square of 5: " + square.apply(5));
        System.out.println("55 + 72: " + add.apply(55, 72));
        System.out.println("17 is adult: " + isAdult.test(17));
        System.out.println("Vinay comes after Appu: " + comesAfter.test("Vinay", "Appu"));
        System.out.println("Generated reference: " + referenceId.get());

        EmployeeBonus bonus = employee -> employee.salary().multiply(new BigDecimal("0.10"));
        System.out.println("John's bonus: " + bonus.calculate(employees.get(0)));

        PrintNum printer = System.out::println;
        for (int i = 1; i <= 5; i++) {
            printer.print(i);
        }

        System.out.println("\n--- 2. Method reference and sorting ---");
        List<String> names = new ArrayList<>(List.of("Manoj", "Sri Ram", "Vinay", "Appu"));
        names.sort(String::compareToIgnoreCase);
        System.out.println("Sorted names: " + names);

        employees.sort(Comparator.comparing(Employee::salary));
        employees.forEach(System.out::println);

        System.out.println("\n--- 3. Floating-point surprise ---");
        System.out.println("0.1 + 0.2 using double: " + (0.1 + 0.2));
        BigDecimal decimalResult = new BigDecimal("0.1").add(new BigDecimal("0.2"));
        System.out.println("0.1 + 0.2 using BigDecimal: " + decimalResult);

        BigDecimal salary = new BigDecimal("75000.00");
        BigDecimal taxRate = new BigDecimal("0.185");
        BigDecimal tax = salary.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        System.out.println("Tax on 75000 at 18.5%: " + tax);

        System.out.println("\n--- 4. map versus flatMap ---");
        List<List<String>> skillLists = employees.stream()
                .map(Employee::skills)
                .toList();
        List<String> allSkills = employees.stream()
                .flatMap(employee -> employee.skills().stream())
                .distinct()
                .sorted()
                .toList();
        System.out.println("Nested skills: " + skillLists);
        System.out.println("Flattened unique skills: " + allSkills);

        System.out.println("\n--- 5. Department payroll summary ---");
        Map<String, DoubleSummaryStatistics> summaries = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        TreeMap::new,
                        Collectors.summarizingDouble(employee -> employee.salary().doubleValue())
                ));

        summaries.forEach((department, stats) -> System.out.printf(
                "%-10s count=%d total=%.2f average=%.2f min=%.2f max=%.2f%n",
                department, stats.getCount(), stats.getSum(), stats.getAverage(),
                stats.getMin(), stats.getMax()
        ));

        System.out.println("\n--- 6. Department tax summary ---");
        Map<String, BigDecimal> taxByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        TreeMap::new,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                employee -> employee.salary().multiply(taxRate)
                                        .setScale(2, RoundingMode.HALF_UP),
                                BigDecimal::add
                        )
                ));
        taxByDepartment.forEach((department, totalTax) ->
                System.out.println(department + " tax = " + totalTax));

        System.out.println("\n--- 7. Salary bands using partitioningBy ---");
        Map<Boolean, List<Employee>> salaryBands = employees.stream()
                .collect(Collectors.partitioningBy(
                        employee -> employee.salary().compareTo(new BigDecimal("60000")) >= 0
                ));
        System.out.println("Salary >= 60000: " +
                salaryBands.get(true).stream().map(Employee::name).toList());
        System.out.println("Salary < 60000: " +
                salaryBands.get(false).stream().map(Employee::name).toList());

        System.out.println("\n--- 8. reduce: valid and invalid reductions ---");
        List<Integer> numbers = List.of(1, 2, 3, 4);
        int sum = numbers.stream().reduce(0, Integer::sum);
        int sequentialSubtract = numbers.stream().reduce(0, (a, b) -> a - b);
        int parallelSubtract = numbers.parallelStream().reduce(0, (a, b) -> a - b);
        System.out.println("Sum using reduce: " + sum);
        System.out.println("Sequential subtraction: " + sequentialSubtract);
        System.out.println("Parallel subtraction: " + parallelSubtract);
        System.out.println("Subtraction is not associative, so parallel reduction is not valid here.");

        System.out.println("\n--- 9. Shared mutable state versus collect ---");
        List<Integer> unsafeResults = new ArrayList<>();
        numbers.parallelStream().forEach(unsafeResults::add);
        System.out.println("Parallel forEach into shared ArrayList (do not rely on this): " + unsafeResults);

        List<Integer> safeResults = numbers.parallelStream().toList();
        System.out.println("Collected result: " + safeResults);

        System.out.println("\n--- 10. Optional and eager versus lazy fallback ---");
        Optional<String> present = Optional.of("Payroll ready");
        Optional<String> empty = Optional.empty();

        System.out.println(present.map(String::toUpperCase).orElse("NOT AVAILABLE"));
        System.out.println(empty.orElseGet(() -> createFallback()));
        System.out.println("orElse evaluates its argument even when a value exists:");
        System.out.println(present.orElse(createFallback()));
        System.out.println("orElseGet calls the supplier only when the Optional is empty:");
        System.out.println(present.orElseGet(() -> createFallback()));
    }

    private static String createFallback() {
        System.out.println("Fallback calculation executed");
        return "NOT AVAILABLE";
    }
}
