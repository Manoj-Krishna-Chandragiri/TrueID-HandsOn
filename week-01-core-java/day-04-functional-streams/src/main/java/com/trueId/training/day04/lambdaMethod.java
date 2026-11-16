package com.trueId.training.day04;

import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface EmployeeBonus{
    double calculate(Employee e);
}
@FunctionalInterface
interface PrintNum{
    void print(int number);
}
@FunctionalInterface
interface Message{
    void display();
}
public class lambdaMethod {
    static List<Employee> employees = Arrays.asList(
            new Employee(1, "John", "IT", 75000, 28),
            new Employee(2, "David", "HR", 45000, 32),
            new Employee(3, "Smith", "IT", 90000, 35),
            new Employee(4, "Mary", "Finance", 60000, 29),
            new Employee(5, "Peter", "HR", 50000, 26),
            new Employee(6, "Steve", "IT", 85000, 31),
            new Employee(7, "Alice", "Finance", 70000, 30),
            new Employee(8, "Robert", "Sales", 40000, 24),
            new Employee(9, "James", "Sales", 55000, 27),
            new Employee(10, "Emma", "Finance", 95000, 34)
    );

    public static void main(String[] args) {
        //Print Hello Java using a lambda
        Runnable r = ()-> System.out.println("Hello Java");

        Consumer<String> name= s -> System.out.println("My name is "+s);

        Function<Integer,Integer> sqr=n->n*n;

        BiFunction<Integer, Integer, Integer> cal=Integer::sum;

        Predicate<Integer> bool= n1->n1>=18;

        BiPredicate<String, String> comp= (name1, name2)-> false;


        //Sorting names
        List<String> names=new ArrayList<>(Arrays.asList("Manoj","Sri Ram","Vinay","Appu"));

        names.sort(String::compareToIgnoreCase);
        System.out.println(names);

        //sort employees by salary

        employees.sort((e1,e2)->Double.compare(e1.getSalary(),e2.getSalary()));

        employees.forEach(System.out::println);

        //MultiLine Lambda

        Message msg = ()->{
            System.out.println("Happy Birthday");
            System.out.println("Thank You!");
        };
        msg.display();
        //Custom FunctionalInterface
        EmployeeBonus bonus= emp->emp.getSalary()*0.10;
        for (Employee empl:employees){
            System.out.println(empl.getName()+"'s Bonus Amount is: "+bonus.calculate(empl));
        }


        r.run();
        name.accept("Manoj");
        System.out.println(cal.apply(55,72));
        System.out.println(bool.test(17));
        System.out.println(comp.test("Manoj","Sri Ram"));
        PrintNum printer=System.out::println;
        for (int i=0;i<10;i++) printer.print(i+1);
        System.out.println(sqr.apply(5));
    }


}
