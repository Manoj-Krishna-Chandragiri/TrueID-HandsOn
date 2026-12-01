package com.trueId.training.day09.behavioralPatterns.Observer.with;

// With Observer: subscribers register for events and are notified by publisher.
import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class EmailSubscriber implements Observer {
    public void update(String message) { System.out.println("Email: " + message); }
}

class SmsSubscriber implements Observer {
    public void update(String message) { System.out.println("SMS: " + message); }
}

class OrderPublisher {
    private final List<Observer> observers = new ArrayList<>();
    void subscribe(Observer observer) { observers.add(observer); }
    void placeOrder() {
        System.out.println("Order placed");
        for (Observer observer : observers) observer.update("Your order was placed");
    }
}

public class Main {
    public static void main(String[] args) {
        OrderPublisher orders = new OrderPublisher();
        orders.subscribe(new EmailSubscriber());
        orders.subscribe(new SmsSubscriber());
        orders.placeOrder();
    }
}
