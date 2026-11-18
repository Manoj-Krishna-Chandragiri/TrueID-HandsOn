package com.trueId.training.day09.solidPrinciples.dependencyInversion.with;

public class NotificationService {

    private NotificationChannel channel;

    public NotificationService(NotificationChannel channel) {
        this.channel = channel;
    }

    public void notifyUser(String message) {
        channel.send(message);
    }
}
