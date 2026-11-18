
package com.trueId.training.day09.solidPrinciples.dependencyInversion.without;

class EmailService {

    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class NotificationService {

    private EmailService emailService = new EmailService();

    public void notifyUser(String message) {
        emailService.send(message);
    }
}

public class Main {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.notifyUser("Your order has been shipped");
    }
}
