package com.trueId.training.day09.creationalPatterns.prototype.without;

public class Main {

    public static void main(String[] args) {

        Document doc1 = new Document(
                "TrueID",
                "Employee Information",
                "Confidential",
                "John"
        );

        Document doc2 = new Document(
                "TrueID",
                "Employee Information",
                "Confidential",
                "David"
        );

        Document doc3 = new Document(
                "TrueID",
                "Employee Information",
                "Confidential",
                "Robert"
        );

        doc1.display();
        doc2.display();
        doc3.display();
    }
}