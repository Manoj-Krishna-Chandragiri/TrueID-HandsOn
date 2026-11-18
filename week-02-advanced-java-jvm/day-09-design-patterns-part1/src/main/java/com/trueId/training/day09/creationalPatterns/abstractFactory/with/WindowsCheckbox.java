package com.trueId.training.day09.creationalPatterns.abstractFactory.with;

public class WindowsCheckbox implements Checkbox {

    @Override
    public void render() {
        System.out.println("Rendering Windows Checkbox");
    }
}