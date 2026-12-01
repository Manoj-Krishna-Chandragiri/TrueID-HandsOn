package com.trueId.training.day09.behavioralPatterns.Strategy.with;

// With Strategy: payment algorithms are interchangeable objects.
interface PaymentStrategy {
    void pay(double amount);
}

class CardPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid by card: " + amount); }
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid by UPI: " + amount); }
}

class PaymentService {
    private final PaymentStrategy strategy;
    PaymentService(PaymentStrategy strategy) { this.strategy = strategy; }
    void checkout(double amount) { strategy.pay(amount); }
}

public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService(new UpiPayment());
        service.checkout(500);
    }
}
