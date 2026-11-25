package com.trueId.training.day09.behavioralPatterns.strategy.with;

public class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("Processing Card payment: " + amount);
    }
}