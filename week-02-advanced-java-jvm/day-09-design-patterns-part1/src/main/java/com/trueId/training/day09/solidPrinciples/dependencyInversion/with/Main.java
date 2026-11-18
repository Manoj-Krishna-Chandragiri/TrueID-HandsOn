package com.trueId.training.day09.solidPrinciples.dependencyInversion.with;

public class Main {

    public static void main(String[] args) {

        NotificationChannel channel = new EmailService();

        NotificationService service = new NotificationService(channel);

        service.notifyUser("Your order has been shipped");
    }
}
