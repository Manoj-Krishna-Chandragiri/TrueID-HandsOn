package com.trueId.training.day09.behavioralPatterns.TemplateMethod.with;

// With Template Method: base class fixes the algorithm structure;
// subclasses customize selected steps.
abstract class Report {
    public final void generate() {
        openSource();
        buildReport();
        closeSource();
    }
    private void openSource() { System.out.println("Open data source"); }
    protected abstract void buildReport();
    private void closeSource() { System.out.println("Close data source"); }
}

class PdfReport extends Report {
    protected void buildReport() { System.out.println("Build PDF report"); }
}

class CsvReport extends Report {
    protected void buildReport() { System.out.println("Build CSV report"); }
}

public class Main {
    public static void main(String[] args) {
        new PdfReport().generate();
        new CsvReport().generate();
    }
}
