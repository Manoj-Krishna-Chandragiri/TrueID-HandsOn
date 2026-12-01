package com.trueId.training.day09.behavioralPatterns.Command.without;

// the caller directly knows the receiver and its methods.
class Light {
    void turnOn() { System.out.println("Light is ON"); }
}

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        // The remote-control code is coupled directly to Light.
        light.turnOn();
    }
}
