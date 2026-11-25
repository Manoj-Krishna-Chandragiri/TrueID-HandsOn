package com.trueId.training.day09.behavioralPatterns.strategy.with;

public class NetBankingPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("Processing Net Banking payment: " + amount);
    }
}