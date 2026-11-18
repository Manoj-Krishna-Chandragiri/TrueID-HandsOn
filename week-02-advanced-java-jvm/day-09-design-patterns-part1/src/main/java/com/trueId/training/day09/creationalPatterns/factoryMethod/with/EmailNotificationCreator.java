package com.trueId.training.day09.creationalPatterns.factoryMethod.with;

public class EmailNotificationCreator extends NotificationCreator {

    @Override
    public Notification createNotification() {

        return new EmailNotification();
    }
}