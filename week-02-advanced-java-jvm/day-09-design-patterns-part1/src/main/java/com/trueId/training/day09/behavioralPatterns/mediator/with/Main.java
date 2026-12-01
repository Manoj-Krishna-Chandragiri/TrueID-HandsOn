package com.trueId.training.day09.behavioralPatterns.Mediator.with;

// With Mediator: components communicate through a central mediator.
interface HomeMediator {
    void pressPowerButton();
}

class Fan {
    void start() { System.out.println("Fan started"); }
}

class SmartHomeMediator implements HomeMediator {
    private final Fan fan;
    SmartHomeMediator(Fan fan) { this.fan = fan; }
    public void pressPowerButton() { fan.start(); }
}

class Button {
    private final HomeMediator mediator;
    Button(HomeMediator mediator) { this.mediator = mediator; }
    void press() { mediator.pressPowerButton(); }
}

public class Main {
    public static void main(String[] args) {
        Fan fan = new Fan();
        HomeMediator mediator = new SmartHomeMediator(fan);
        new Button(mediator).press();
    }
}
