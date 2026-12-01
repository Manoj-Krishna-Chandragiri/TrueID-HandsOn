package com.trueId.training.day09.behavioralPatterns.ChainOfResponsibility.without;

// Without Chain of Responsibility: one class knows every approval step.
public class Main {
    public static void main(String[] args) {
        int amount = 7500;
        String role = "MANAGER";

        if (amount <= 1000) {
            System.out.println("Approved by Team Lead");
        } else if (amount <= 5000 && role.equals("MANAGER")) {
            System.out.println("Approved by Manager");
        } else if (amount <= 10000 && role.equals("DIRECTOR")) {
            System.out.println("Approved by Director");
        } else {
            System.out.println("Request rejected");
        }
    }
}
