package com.trueId.training.day09.structuralPatterns.facade.without;

class Amplifier { void on() { System.out.println("Amp ON"); } }
class Projector { void on() { System.out.println("Projector ON"); } }
class Screen { void down() { System.out.println("Screen DOWN"); } }

public class Main {
    public static void main(String[] args) {
        // Movie start cheyadaniki client 3 classes ni handle cheyali
        new Screen().down();
        new Projector().on();
        new Amplifier().on();
    }
}