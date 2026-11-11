package com.trueId.training.day02;

import com.trueId.training.day02.EmploymentType;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Department engineer = new Department("Dept01", "Software", "Hyderabad");
        Department doctor = new Department("Dept02", "Medical", "Mangalagiri");
        Department pilot = new Department("Dept03", "Aerospace", "Samshabad");

        Designation sde = new Designation("SDE II", 2);
        Designation cardiologist = new Designation("Cardiologist", 5);
        Designation captain = new Designation("Chief Captian", 3);

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Emp01", "Manoj Krishna Chandragiri", engineer, new EmploymentType.Permanent(1000000.0, 2000000.0), sde));
        employees.add(new Employee("Emp02", "Sri Ram Prasad", engineer, new EmploymentType.Intern(10000, 6), sde));
        employees.add(new Employee("Emp03", "Vinay Karthik", doctor, new EmploymentType.Intern(100000, 12), cardiologist));
        employees.add(new Employee("Emp04", "Appu", pilot, new EmploymentType.Contract(1000, 70), captain));

        System.out.println("INITIAL UNSORTED ORDER");
        employees.forEach(Main::printEmployeeDetails);

        Collections.sort(employees);
        System.out.println("\n=== SORTED BY NATURAL ORDER (Employee ID via Comparable) ===");
        employees.forEach(emp->System.out.printf("-> %s : %s%n", emp.empId(), emp.fullName()));

        employees.sort(Comparator.comparing((Employee e)->e.designation().tierLevel()).reversed());
        System.out.println("\n=== SORTED BY DESIGNATION TIER (Custom Comparator - Highest Tier First) ===");
        employees.forEach(emp->System.out.printf("-> %s | %s (Tier %d)%n", emp.empId(), emp.fullName(), emp.designation().tierLevel()));
    }

    public static void printEmployeeDetails(Employee emp){
        System.out.println("ID & Name: "+emp.empId()+" " +emp.fullName());
        System.out.println("Department: "+emp.department().deptName()+ " " +emp.department().location());
        System.out.printf("Designation   : %s (Tier %d)%n", emp.designation().title(), emp.designation().tierLevel());

        String compensationDetails = switch (emp.employmentType()) {
            case EmploymentType.Permanent p->String.format("Permanent | Base: $%.2f | Bonus: $%.2f", p.baseSalary(), p.annualSalary());
            case EmploymentType.Contract c ->String.format("Contract  | Rate: $%.2f/hr | Hours/Wk: %d", c.hourlyRate(), c.weeklyHours());
            case EmploymentType.Intern i->String.format("Intern    | Stipend: $%.2f/mo | Duration: %.2f mos", i.monthlyStipend(), i.duration());
        };
        System.out.printf("Compensation  : %s%n", compensationDetails);
    }


}
