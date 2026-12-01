package com.trueId.training.day09.behavioralPatterns.Observer.without;

// Without Observer: publisher directly calls every interested component.
class EmailAlert {
    void send(String message) { System.out.println("Email: " + message); }
}

class OrderService {
    private final EmailAlert email = new EmailAlert();
    void placeOrder() {
        System.out.println("Order placed");
        email.send("Your order was placed");
        // Adding SMS, push, etc. changes this service.
    }
}

public class Main {
    public static void main(String[] args) {
        new OrderService().placeOrder();
    }
}
