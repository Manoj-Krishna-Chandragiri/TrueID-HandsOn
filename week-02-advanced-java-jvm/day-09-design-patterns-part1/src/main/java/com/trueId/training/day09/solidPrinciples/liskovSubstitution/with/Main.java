package com.trueId.training.day09.solidPrinciples.liskovSubstitution.with;

public class Main {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();

        sparrow.eat();
        penguin.eat();

        Flyable flyingBird = new Sparrow();

        flyingBird.fly();

        Penguin penguinBird = new Penguin();

        penguinBird.swim();
    }
}
