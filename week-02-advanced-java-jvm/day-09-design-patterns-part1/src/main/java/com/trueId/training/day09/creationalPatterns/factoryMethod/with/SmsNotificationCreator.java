package com.trueId.training.day09.creationalPatterns.factoryMethod.with;

public class SmsNotificationCreator extends NotificationCreator {

    @Override
    public Notification createNotification() {

        return new SmsNotification();
    }
}