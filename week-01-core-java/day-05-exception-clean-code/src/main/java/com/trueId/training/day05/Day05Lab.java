package com.trueId.training.day05;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Day05Lab {

    private static final Logger log = Logger.getLogger(Day05Lab.class.getName());

    static class PayrollException extends RuntimeException {
        PayrollException(String message) {
            super(message);
        }

        PayrollException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class InvalidSalaryException extends PayrollException {
        InvalidSalaryException(String message) {
            super(message);
        }
    }

    static class EmployeeNotFoundException extends PayrollException {
        EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    static class PayrollFile implements AutoCloseable {
        private final String name;
        private final boolean failOnClose;

        PayrollFile(String name, boolean failOnClose) {
            this.name = name;
            this.failOnClose = failOnClose;
            System.out.println("Opened " + name);
        }

        void process() throws IOException {
            System.out.println("Processing " + name);
            throw new IOException("Processing failed");
        }

        @Override
        public void close() throws IOException {
            System.out.println("Closing " + name);
            if (failOnClose) {
                throw new IOException("Close failed");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("\n--- 1. Checked and unchecked exceptions ---");
        try {
            readPayrollFile();
        } catch (IOException exception) {
            System.out.println("Checked exception handled: " + exception.getMessage());
        }

        try {
            validateSalary(new java.math.BigDecimal("-100"));
        } catch (InvalidSalaryException exception) {
            System.out.println("Unchecked exception handled: " + exception.getMessage());
        }

        System.out.println("\n--- 2. Exception propagation and cause ---");
        try {
            calculatePayroll();
        } catch (PayrollException exception) {
            System.out.println("Caught at application boundary: " + exception.getMessage());
            System.out.println("Original cause: " + exception.getCause().getMessage());
        }

        System.out.println("\n--- 3. Try-with-resources and suppressed exceptions ---");
        try (PayrollFile file = new PayrollFile("payroll.csv", true)) {
            file.process();
        } catch (Exception exception) {
            System.out.println("Primary exception: " + exception.getMessage());
            for (Throwable suppressed : exception.getSuppressed()) {
                System.out.println("Suppressed exception: " + suppressed.getMessage());
            }
        }

        System.out.println("\n--- 4. Defensive validation ---");
        try {
            validateEmployee(0, "   ", new java.math.BigDecimal("50000"));
        } catch (PayrollException exception) {
            System.out.println("Validation rejected input: " + exception.getMessage());
        }

        try {
            validateEmployee(12, "Manoj", new java.math.BigDecimal("50000"));
            System.out.println("Employee input accepted");
        } catch (PayrollException exception) {
            System.out.println(exception.getMessage());
        }

        System.out.println("\n--- 5. Logging levels ---");
        log.info("Payroll batch started");
        log.warning("One employee record needs review");
        try {
            validateSalary(new java.math.BigDecimal("0"));
        } catch (InvalidSalaryException exception) {
            log.log(Level.SEVERE, "Payroll calculation rejected invalid salary", exception);
        }

        System.out.println("\n--- 6. Defensive copy ---");
        java.util.List<String> incomingSkills = new java.util.ArrayList<>(
                java.util.List.of("Java", "SQL")
        );
        EmployeeProfile profile = new EmployeeProfile("Asha", incomingSkills);
        incomingSkills.add("Injected skill");
        System.out.println("Profile skills after caller changes input: " + profile.skills());
    }

    private static void readPayrollFile() throws IOException {
        throw new IOException("Cannot read payroll file");
    }

    private static void validateSalary(java.math.BigDecimal salary) {
        if (salary == null || salary.signum() <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero");
        }
    }

    private static void calculatePayroll() {
        try {
            readPayrollFile();
        } catch (IOException exception) {
            throw new PayrollException("Unable to calculate payroll", exception);
        }
    }

    private static void validateEmployee(
            int id, String name, java.math.BigDecimal salary) {

        if (id <= 0) {
            throw new PayrollException("Employee ID must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new PayrollException("Employee name is required");
        }
        validateSalary(salary);
    }

    record EmployeeProfile(String name, java.util.List<String> skills) {
        EmployeeProfile {
            skills = java.util.List.copyOf(skills);
        }
    }
}
