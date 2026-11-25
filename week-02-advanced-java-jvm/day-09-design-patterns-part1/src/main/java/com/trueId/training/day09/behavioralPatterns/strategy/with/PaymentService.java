package com.trueId.training.day09.behavioralPatterns.strategy.with;

public class PaymentService {

    private PaymentStrategy paymentStrategy;

    public PaymentService(PaymentStrategy paymentStrategy) {

        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(double amount) {

        paymentStrategy.pay(amount);
    }
}