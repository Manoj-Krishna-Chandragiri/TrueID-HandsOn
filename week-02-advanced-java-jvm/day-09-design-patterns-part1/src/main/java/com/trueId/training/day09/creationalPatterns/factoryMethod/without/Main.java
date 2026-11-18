package com.trueId.training.day09.creationalPatterns.factoryMethod.without;

class EmailNotification {

    public void send() {
        System.out.println("Sending Email");
    }
}

class SmsNotification {

    public void send() {
        System.out.println("Sending SMS");
    }
}

public class Main {

    public static void main(String[] args) {

        String type = "EMAIL";

        if (type.equals("EMAIL")) {

            EmailNotification email = new EmailNotification();
            email.send();

        } else if (type.equals("SMS")) {

            SmsNotification sms = new SmsNotification();
            sms.send();
        }
    }
}