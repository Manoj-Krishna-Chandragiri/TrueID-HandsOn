package com.trueId.training.day09.behavioralPatterns.Interpreter.without;
// Without Interpreter: expression parsing and evaluation are mixed
// into conditionals that become difficult to extend.
public class Main {
    public static void main(String[] args) {
        String expression = "ADD";
        int a = 10, b = 5;
        if (expression.equals("ADD")) {
            System.out.println(a + b);
        } else if (expression.equals("SUBTRACT")) {
            System.out.println(a - b);
        } else {
            System.out.println("Unknown operation");
        }
    }
}
