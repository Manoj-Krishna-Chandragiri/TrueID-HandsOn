
package com.trueId.training.day09.solidPrinciples.openClosed.with;

public class Main {

    public static void main(String[] args) {

        BonusCalculator calculator = new BonusCalculator();

        Employee permanent = new PermanentEmployee();
        Employee contract = new ContractEmployee();
        Employee intern = new Intern();

        System.out.println("Permanent Bonus: "
                + calculator.calculate(permanent));

        System.out.println("Contract Bonus: "
                + calculator.calculate(contract));

        System.out.println("Intern Bonus: "
                + calculator.calculate(intern));
    }
}
