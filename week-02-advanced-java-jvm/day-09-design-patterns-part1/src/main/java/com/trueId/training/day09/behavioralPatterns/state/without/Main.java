package com.trueId.training.day09.behavioralPatterns.State.without;

// Without State: behavior is selected using conditionals and a state string.
class Order {
    private String state = "NEW";

    void pay() {
        if (state.equals("NEW")) {
            state = "PAID";
            System.out.println("Order paid");
        } else if (state.equals("PAID")) {
            System.out.println("Order is already paid");
        } else {
            System.out.println("Cannot pay this order");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.pay();
        order.pay();
    }
}
