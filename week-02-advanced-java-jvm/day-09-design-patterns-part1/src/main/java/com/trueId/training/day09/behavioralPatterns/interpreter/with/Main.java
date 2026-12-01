package com.trueId.training.day09.behavioralPatterns.Interpreter.with;

// With Interpreter: each grammar rule is represented by an expression.
interface Expression {
    int interpret();
}

class NumberExpression implements Expression {
    private final int value;
    NumberExpression(int value) { this.value = value; }
    public int interpret() { return value; }
}

class AddExpression implements Expression {
    private final Expression left, right;
    AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }
    public int interpret() { return left.interpret() + right.interpret(); }
}

class SubtractExpression implements Expression {
    private final Expression left, right;
    SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }
    public int interpret() { return left.interpret() - right.interpret(); }
}

public class Main {
    public static void main(String[] args) {
        Expression calculation = new AddExpression(
            new NumberExpression(10),
            new SubtractExpression(new NumberExpression(8), new NumberExpression(3))
        );
        System.out.println("Result: " + calculation.interpret()); // 15
    }
}
