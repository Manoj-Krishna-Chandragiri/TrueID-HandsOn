package com.trueId.training.day09.structuralPatterns.adapter.with;

interface Printer {
    void print(String text);
}

class LegacyPrinter {
    void printOldFormat(String text) {
        System.out.println("Legacy Print: " + text);
    }
}

class PrinterAdapter implements Printer {
    private final LegacyPrinter legacyPrinter;

    PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print(String text) {
        legacyPrinter.printOldFormat(text); // translation
    }
}

public class Main {
    public static void main(String[] args) {
        Printer printer = new PrinterAdapter(new LegacyPrinter());
        printer.print("Hello Exam"); // client expects print()
    }
}