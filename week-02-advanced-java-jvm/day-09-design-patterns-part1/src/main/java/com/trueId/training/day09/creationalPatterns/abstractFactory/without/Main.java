package com.trueId.training.day09.creationalPatterns.abstractFactory.without;

public class Main {

    public static void main(String[] args) {

        String operatingSystem = "WINDOWS";

        if (operatingSystem.equals("WINDOWS")) {

            WindowsButton button = new WindowsButton();
            WindowsCheckbox checkbox = new WindowsCheckbox();

            button.render();
            checkbox.render();

        } else if (operatingSystem.equals("MAC")) {

            MacButton button = new MacButton();
            MacCheckbox checkbox = new MacCheckbox();

            button.render();
            checkbox.render();
        }
    }
}