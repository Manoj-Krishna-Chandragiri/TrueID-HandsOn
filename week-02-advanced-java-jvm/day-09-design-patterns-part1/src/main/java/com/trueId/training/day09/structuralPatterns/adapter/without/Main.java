package com.trueId.training.day09.structuralPatterns.adapter.without;

class LegacyPrinter {
    void printOldFormat(String text) {
        System.out.println("Legacy Print: " + text);
    }
}

public class Main {
    public static void main(String[] args) {
        LegacyPrinter printer = new LegacyPrinter();
        // Client expects print(String), kani LegacyPrinter lo printOldFormat(String) undi
        printer.printOldFormat("Hello Exam");
    }
}