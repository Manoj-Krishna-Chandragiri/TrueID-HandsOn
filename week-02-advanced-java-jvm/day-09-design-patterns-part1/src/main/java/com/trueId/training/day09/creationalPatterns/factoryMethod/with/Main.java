package com.trueId.training.day09.creationalPatterns.factoryMethod.with;

public class Main {

    public static void main(String[] args) {

        NotificationCreator creator =
                new EmailNotificationCreator();

        creator.sendNotification();

        creator = new SmsNotificationCreator();

        creator.sendNotification();
    }
}