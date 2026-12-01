package com.trueId.training.day09.behavioralPatterns.TemplateMethod.without;

// Without Template Method: each workflow repeats the same overall steps.
class PdfReport {
    void generate() {
        System.out.println("Open data source");
        System.out.println("Build PDF report");
        System.out.println("Close data source");
    }
}

class CsvReport {
    void generate() {
        System.out.println("Open data source");
        System.out.println("Build CSV report");
        System.out.println("Close data source");
    }
}

public class Main {
    public static void main(String[] args) {
        new PdfReport().generate();
        new CsvReport().generate();
    }
}
