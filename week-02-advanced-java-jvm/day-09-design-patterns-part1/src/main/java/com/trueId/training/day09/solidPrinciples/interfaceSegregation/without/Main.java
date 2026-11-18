package com.trueId.training.day09.solidPrinciples.interfaceSegregation.without;

interface Printer {

    void print();

    void scan();

    void fax();
}

class BasicPrinter implements Printer {

    @Override
    public void print() {
        System.out.println("Printing document");
    }

    @Override
    public void scan() {
        throw new UnsupportedOperationException(
                "Scanning not supported"
        );
    }

    @Override
    public void fax() {
        throw new UnsupportedOperationException(
                "Fax not supported"
        );
    }
}

class AdvancedPrinter implements Printer {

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

public class Main {

    public static void main(String[] args) {

        Printer printer = new BasicPrinter();

        printer.print();

        printer.scan();
    }
}
