
package com.trueId.training.day09.solidPrinciples.openClosed.without;

class BonusCalculator {

    public double calculate(String employeeType) {

        if (employeeType.equals("PERMANENT")) {
            return 5000;
        }

        else if (employeeType.equals("CONTRACT")) {
            return 2000;
        }

        else if (employeeType.equals("INTERN")) {
            return 1000;
        }

        return 0;
    }
}

public class Main {

    public static void main(String[] args) {

        BonusCalculator calculator = new BonusCalculator();

        System.out.println("Permanent Bonus: "
                + calculator.calculate("PERMANENT"));

        System.out.println("Contract Bonus: "
                + calculator.calculate("CONTRACT"));

        System.out.println("Intern Bonus: "
                + calculator.calculate("INTERN"));
    }
}
