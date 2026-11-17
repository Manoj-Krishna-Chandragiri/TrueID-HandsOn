package com.trueId.training.week01;

import java.util.*;
import java.util.stream.Collectors;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.trueId.training.shared.EmployeeRecord;
import com.trueId.training.shared.DepartmentInfo;
import com.trueId.training.shared.DesignationInfo;
import com.trueId.training.shared.EmploymentCategory;
import com.trueId.training.shared.SampleEmployees;
import com.trueId.training.day05.EmployeeValidationRules;
import com.trueId.training.day05.PayrollCalculationService;

public class EmployeeManagementApp {
    private static final Logger LOGGER=Logger.getLogger(EmployeeManagementApp.class.getName());
    private final Map<Integer,EmployeeRecord> employees=new LinkedHashMap<>();
    private final Scanner scanner=new Scanner(System.in);
    private final PayrollCalculationService payrollService=new PayrollCalculationService();

    public static void main(String[] args) {
        new EmployeeManagementApp().run();
    }

    private void run() {
        SampleEmployees.create().forEach(e -> employees.put(e.id(),e));
        boolean running=true;

        while(running) {
            printMenu();
            try {
                switch(readInt("Choose: ")) {
                    case 1 -> addEmployee();
                    case 2 -> listEmployees();
                    case 3 -> searchEmployee();
                    case 4 -> updateEmployee();
                    case 5 -> deleteEmployee();
                    case 6 -> showDepartmentSummary();
                    case 7 -> showPayroll();
                    case 8 -> searchByDepartment();
                    case 9 -> sortBySalary();
                    case 10 -> running=false;
                    default -> System.out.println("Invalid choice");
                }
            } catch(RuntimeException e) {
                System.out.println("Error: "+e.getMessage());
                LOGGER.log(Level.FINE,"Operation failed",e);
            }
        }
        System.out.println("Application closed");
    }

    private void printMenu() {
        System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Employee Details");
        System.out.println("5. Delete Employee");
        System.out.println("6. Department Summary");
        System.out.println("7. Payroll Summary");
        System.out.println("8. Search by Department");
        System.out.println("9. Sort Employees by Salary");
        System.out.println("10. Exit");
    }

    private void addEmployee() {
        int id=readInt("Employee ID: ");

        if(employees.containsKey(id)) {
            throw new IllegalArgumentException("Employee ID already exists");
        }

        EmployeeRecord employee=createEmployee(id);
        EmployeeValidationRules.validate(employee);
        employees.put(id,employee);
        System.out.println("Employee added successfully");
    }

    private EmployeeRecord createEmployee(int id) {
        String name=readText("Name: ");
        String department=readText("Department: ");
        String designation=readText("Designation: ");
        double salary=readDouble("Monthly salary: ");
        EmploymentCategory category=readCategory();

        return new EmployeeRecord(
                id,name,
                new DepartmentInfo(Math.max(id,1),department),
                new DesignationInfo(Math.max(id,1),designation),
                category,salary
        );
    }

    private void listEmployees() {
        if(employees.isEmpty()) {
            System.out.println("No employees found");
            return;
        }

        employees.values().stream()
                .sorted(Comparator.comparing(EmployeeRecord::name))
                .forEach(System.out::println);
    }

    private void searchEmployee() {
        int id=readInt("Employee ID: ");
        EmployeeRecord employee=employees.get(id);

        if(employee==null) {
            System.out.println("Employee not found");
        } else {
            System.out.println(employee);
        }
    }

    private void updateEmployee() {
        int id=readInt("Enter Employee ID to update: ");
        EmployeeRecord existing=employees.get(id);

        if(existing==null) {
            System.out.println("Employee not found");
            return;
        }

        System.out.println("Current details: "+existing);
        System.out.println("Enter updated details:");

        EmployeeRecord updated=createEmployee(id);
        EmployeeValidationRules.validate(updated);
        employees.put(id,updated);

        System.out.println("Employee updated successfully");
    }

    private void deleteEmployee() {
        int id=readInt("Enter Employee ID to delete: ");
        EmployeeRecord employee=employees.get(id);

        if(employee==null) {
            System.out.println("Employee not found");
            return;
        }

        System.out.println("Employee details: "+employee);
        String confirmation=readText("Confirm deletion? (Y/N): ");

        if(confirmation.equalsIgnoreCase("Y")) {
            employees.remove(id);
            System.out.println("Employee deleted successfully");
        } else {
            System.out.println("Deletion cancelled");
        }
    }

    private void showDepartmentSummary() {
        if(employees.isEmpty()) {
            System.out.println("No employee data available");
            return;
        }

        Map<String,List<EmployeeRecord>> departments=employees.values().stream()
                .collect(Collectors.groupingBy(e -> e.department().name(),
                        TreeMap::new, Collectors.toList()
                ));

        System.out.println("\n========== DEPARTMENT SUMMARY ==========");

        departments.forEach((department,list) -> {
            long count=list.size();
            double total=list.stream()
                    .mapToDouble(EmployeeRecord::monthlySalary)
                    .sum();

            double average=total/count;

            System.out.println("\nDepartment: "+department);
            System.out.println("Employee Count: "+count);
            System.out.printf("Total Salary: %.2f%n",total);
            System.out.printf("Average Salary: %.2f%n",average);
        });
    }

    private void showPayroll() {
        double total=payrollService.calculateMonthlyPayroll(employees.values());
        double average=employees.isEmpty()?0:total/employees.size();

        System.out.printf("Total Monthly Payroll: %.2f%n",total);
        System.out.printf("Average Monthly Salary: %.2f%n",average);
    }

    private void searchByDepartment() {
        String department=readText("Enter department name: ");

        List<EmployeeRecord> result=employees.values().stream()
                .filter(e -> e.department().name().equalsIgnoreCase(department))
                .toList();

        if(result.isEmpty()) {
            System.out.println("No employees found in this department");
        } else {
            result.forEach(System.out::println);
            System.out.println("Employee Count: "+result.size());
        }
    }

    private void sortBySalary() {
        if(employees.isEmpty()) {
            System.out.println("No employees found");
            return;
        }

        employees.values().stream()
                .sorted(Comparator.comparingDouble(EmployeeRecord::monthlySalary).reversed())
                .forEach(System.out::println);
    }

    private EmploymentCategory readCategory() {
        System.out.println("Employment Type:");
        System.out.println("1. Full-time");
        System.out.println("2. Part-time");
        System.out.println("3. Contract");
        System.out.println("4. Intern");

        return switch(readInt("Choose: ")) {
            case 1 -> EmploymentCategory.FULL_TIME;
            case 2 -> EmploymentCategory.PART_TIME;
            case 3 -> EmploymentCategory.CONTRACT;
            case 4 -> EmploymentCategory.INTERN;
            default -> throw new IllegalArgumentException("Invalid employment type");
        };
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        double value=Double.parseDouble(scanner.nextLine().trim());

        if(!Double.isFinite(value) || value<0) {
            throw new IllegalArgumentException("Enter a valid positive salary");
        }

        return value;
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        String value=scanner.nextLine().trim();

        if(value.isBlank()) {
            throw new IllegalArgumentException("Value cannot be empty");
        }

        return value;
    }
}