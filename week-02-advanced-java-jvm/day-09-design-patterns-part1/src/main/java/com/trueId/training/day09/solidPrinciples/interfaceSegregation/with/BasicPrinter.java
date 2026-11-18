package com.trueId.training.day09.solidPrinciples.interfaceSegregation.with;

public class BasicPrinter implements Printer {

    @Override
    public void print() {
        System.out.println("Printing document");
    }
}
