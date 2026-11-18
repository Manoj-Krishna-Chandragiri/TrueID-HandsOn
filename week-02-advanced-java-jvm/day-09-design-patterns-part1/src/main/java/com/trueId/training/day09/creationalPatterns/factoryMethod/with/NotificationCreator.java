package com.trueId.training.day09.creationalPatterns.factoryMethod.with;

public abstract class NotificationCreator {

    public abstract Notification createNotification();

    public void sendNotification() {

        Notification notification = createNotification();

        notification.send();
    }
}