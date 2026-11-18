package com.trueId.training.day09.solidPrinciples.liskovSubstitution.with;

public class Sparrow extends Bird implements Flyable {

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}
