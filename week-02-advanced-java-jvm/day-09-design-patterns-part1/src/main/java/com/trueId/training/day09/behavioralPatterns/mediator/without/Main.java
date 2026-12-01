package com.trueId.training.day09.behavioralPatterns.Mediator.without;

// Without Mediator: colleagues communicate directly with one another.
class Fan {
    void start() { System.out.println("Fan started"); }
}

class Button {
    void press(Fan fan) {
        fan.start(); // Button must know Fan directly.
    }
}

public class Main {
    public static void main(String[] args) {
        new Button().press(new Fan());
    }
}
