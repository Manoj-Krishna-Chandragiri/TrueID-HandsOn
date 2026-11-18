package com.trueId.training.day09.solidPrinciples.interfaceSegregation.with;

public class AdvancedPrinter implements Printer, Scanner, Fax {

    @Override
    public void print() {
        System.out.println("Printing document");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document");
    }

    @Override
    public void fax() {
        System.out.println("Sending fax");
    }
}
