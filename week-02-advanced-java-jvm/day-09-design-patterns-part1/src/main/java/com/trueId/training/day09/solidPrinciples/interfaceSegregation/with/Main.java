
package com.trueId.training.day09.solidPrinciples.interfaceSegregation.with;

public class Main {

    public static void main(String[] args) {

        BasicPrinter basic = new BasicPrinter();

        basic.print();

        AdvancedPrinter advanced = new AdvancedPrinter();

        advanced.print();
        advanced.scan();
        advanced.fax();
    }
}
