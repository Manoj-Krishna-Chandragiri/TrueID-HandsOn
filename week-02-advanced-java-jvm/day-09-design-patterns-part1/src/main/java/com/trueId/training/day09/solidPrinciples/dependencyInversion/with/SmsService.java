package com.trueId.training.day09.solidPrinciples.dependencyInversion.with;

public class SmsService implements NotificationChannel {

    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
