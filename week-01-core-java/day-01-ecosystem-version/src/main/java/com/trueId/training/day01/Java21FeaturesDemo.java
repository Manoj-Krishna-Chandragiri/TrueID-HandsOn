package com.trueId.training.day01;

public class Java21FeaturesDemo {
    public static void main(String[] args) {
        EmployeeView employee=new EmployeeView("Arun", "Engineering");
        System.out.println(employee.name()+" works in "+employee.department());

        Notification notification=new EmailNotification("Welcome to Java 21");
        String message=switch(notification) {
            case EmailNotification email -> "Email: "+email.message();
            case SmsNotification sms -> "SMS: "+sms.message();
        };
        System.out.println(message);

        Object value="Modern Java";
        if(value instanceof String text) System.out.println(text.toUpperCase());

        String report="""
                Java 21 practice
                Records, sealed types and switch patterns
                """;
        System.out.println(report);
    }

    record EmployeeView(String name,String department) {}

    sealed interface Notification permits EmailNotification,SmsNotification {}
    record EmailNotification(String message) implements Notification {}
    record SmsNotification(String message) implements Notification {}
}
