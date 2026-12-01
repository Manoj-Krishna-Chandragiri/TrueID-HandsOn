package com.trueId.training.day09.behavioralPatterns.Strategy.without;

// Without Strategy: one method contains every algorithm branch.
class PaymentService {
    void pay(String type, double amount) {
        if (type.equals("CARD")) {
            System.out.println("Paid by card: " + amount);
        } else if (type.equals("UPI")) {
            System.out.println("Paid by UPI: " + amount);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        new PaymentService().pay("UPI", 500);
    }
}
