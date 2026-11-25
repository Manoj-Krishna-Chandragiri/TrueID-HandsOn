package com.trueId.training.day09.behavioralPatterns.strategy.without;

public class PaymentService {

    public void pay(String paymentType, double amount) {

        if (paymentType.equals("UPI")) {

            System.out.println("Processing UPI payment: " + amount);

        } else if (paymentType.equals("CARD")) {

            System.out.println("Processing Card payment: " + amount);

        } else if (paymentType.equals("NETBANKING")) {

            System.out.println("Processing Net Banking payment: " + amount);

        } else {

            System.out.println("Invalid payment method");
        }
    }
}