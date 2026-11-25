package com.trueId.training.day09.structuralPatterns.decorator.with;

interface Coffee {
    int cost();
}

class BasicCoffee implements Coffee {
    public int cost() { return 50; }
}

abstract class CoffeeDecorator implements Coffee {
    protected final Coffee coffee;
    CoffeeDecorator(Coffee coffee) { this.coffee = coffee; }
}

class MilkDecorator extends CoffeeDecorator {
    MilkDecorator(Coffee coffee) { super(coffee); }
    public int cost() { return coffee.cost() + 10; }
}

class SugarDecorator extends CoffeeDecorator {
    SugarDecorator(Coffee coffee) { super(coffee); }
    public int cost() { return coffee.cost() + 5; }
}

public class Main {
    public static void main(String[] args) {
        Coffee order = new SugarDecorator(new MilkDecorator(new BasicCoffee()));
        System.out.println("Cost: " + order.cost()); // 50 + 10 + 5 = 65
    }
}