package com.trueId.training.day09.creationalPatterns.prototype.without;

public class Document {

    private String company;
    private String header;
    private String footer;
    private String employeeName;

    public Document(String company, String header,
                    String footer, String employeeName) {

        this.company = company;
        this.header = header;
        this.footer = footer;
        this.employeeName = employeeName;
    }

    public void display() {

        System.out.println("Company: " + company);
        System.out.println("Header: " + header);
        System.out.println("Footer: " + footer);
        System.out.println("Employee: " + employeeName);

        System.out.println();
    }
}