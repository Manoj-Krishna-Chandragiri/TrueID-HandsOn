package com.trueId.training.day09.creationalPatterns.prototype.with;

public class Main {

    public static void main(String[] args) {

        Document original = new Document(
                "TrueID",
                "Employee Information",
                "Confidential",
                "John"
        );

        Document doc1 = original.copy();

        Document doc2 = original.copy();

        doc1.setEmployeeName("David");

        doc2.setEmployeeName("Robert");

        System.out.println("Original Document:");
        original.display();

        System.out.println("Copied Document 1:");
        doc1.display();

        System.out.println("Copied Document 2:");
        doc2.display();
    }
}