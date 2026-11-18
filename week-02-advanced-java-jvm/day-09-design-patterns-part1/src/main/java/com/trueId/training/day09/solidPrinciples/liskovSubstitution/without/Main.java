package com.trueId.training.day09.solidPrinciples.liskovSubstitution.without;

class Bird {

    public void fly() {
        System.out.println("Bird is flying");
    }
}

class Sparrow extends Bird {

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Penguin extends Bird {

    @Override
    public void fly() {
        throw new UnsupportedOperationException(
                "Penguins cannot fly"
        );
    }
}

public class Main {

    public static void main(String[] args) {

        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();

        sparrow.fly();

        penguin.fly();
    }
}
