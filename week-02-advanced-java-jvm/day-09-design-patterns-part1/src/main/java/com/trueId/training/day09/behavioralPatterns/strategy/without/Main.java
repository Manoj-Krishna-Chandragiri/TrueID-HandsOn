package com.trueId.training.day09.behavioralPatterns.strategy.without;

public class Main {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        service.pay("UPI", 1000);

        service.pay("CARD", 2500);

        service.pay("NETBANKING", 5000);
    }
}