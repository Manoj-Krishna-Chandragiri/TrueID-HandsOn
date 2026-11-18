package com.trueId.training.day09.creationalPatterns.factoryMethod.with;

public class EmailNotification implements Notification {

    @Override
    public void send() {
        System.out.println("Sending Email");
    }
}