package com.trueId.training.day09.creationalPatterns.prototype.with;

public class Document implements Prototype<Document> {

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

    public Document(Document original) {

        this.company = original.company;
        this.header = original.header;
        this.footer = original.footer;
        this.employeeName = original.employeeName;
    }

    @Override
    public Document copy() {

        return new Document(this);
    }

    public void setEmployeeName(String employeeName) {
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