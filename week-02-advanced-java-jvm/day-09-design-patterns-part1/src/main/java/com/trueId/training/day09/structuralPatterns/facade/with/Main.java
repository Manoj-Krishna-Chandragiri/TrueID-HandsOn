package com.trueId.training.day09.structuralPatterns.facade.with;

class Amplifier { void on() { System.out.println("Amp ON"); } }
class Projector { void on() { System.out.println("Projector ON"); } }
class Screen { void down() { System.out.println("Screen DOWN"); } }

class HomeTheaterFacade {
    private final Amplifier amp = new Amplifier();
    private final Projector projector = new Projector();
    private final Screen screen = new Screen();

    void watchMovie() {
        screen.down();
        projector.on();
        amp.on();
    }
}

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade theater = new HomeTheaterFacade();
        theater.watchMovie(); // okka simple call
    }
}