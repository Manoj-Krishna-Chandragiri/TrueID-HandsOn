package com.trueId.training.day09.behavioralPatterns.strategy.with;

public class Main {

    public static void main(String[] args) {

        PaymentService upiService = new PaymentService(new UpiPayment());

        upiService.makePayment(1000);

        PaymentService cardService = new PaymentService(new CardPayment());

        cardService.makePayment(2500);

        PaymentService netBankingService = new PaymentService(new NetBankingPayment());

        netBankingService.makePayment(5000);
    }
}