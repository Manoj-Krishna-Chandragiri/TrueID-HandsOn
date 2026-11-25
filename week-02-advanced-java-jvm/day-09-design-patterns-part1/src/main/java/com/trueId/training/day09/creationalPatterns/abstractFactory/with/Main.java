package com.trueId.training.day09.creationalPatterns.abstractFactory.with;

public class Main {

    public static void main(String[] args) {

        UIFactory factory = new MacFactory();

        Button button = factory.createButton();

        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();
    }
}