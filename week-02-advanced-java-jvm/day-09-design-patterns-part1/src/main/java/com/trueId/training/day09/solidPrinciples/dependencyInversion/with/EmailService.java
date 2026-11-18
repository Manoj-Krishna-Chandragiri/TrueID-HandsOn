package com.trueId.training.day09.solidPrinciples.dependencyInversion.with;

public class EmailService implements NotificationChannel {

    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
