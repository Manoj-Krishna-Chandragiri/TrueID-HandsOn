package com.trueId.training.day09.behavioralPatterns.State.with;

// With State: each state class owns the behavior valid in that state.
interface OrderState {
    void pay(Order order);
}

class NewOrder implements OrderState {
    public void pay(Order order) {
        System.out.println("Order paid");
        order.setState(new PaidOrder());
    }
}

class PaidOrder implements OrderState {
    public void pay(Order order) {
        System.out.println("Order is already paid");
    }
}

class Order {
    private OrderState state = new NewOrder();
    void setState(OrderState state) { this.state = state; }
    void pay() { state.pay(this); }
}

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.pay();
        order.pay();
    }
}
