package com.trueId.training.day09.structuralPatterns.decorator.without;

class Coffee {
    int cost() { return 50; }
}

class MilkAndSugarCoffee extends Coffee {
    @Override
    int cost() { return super.cost() + 10 + 5; }
}

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new MilkAndSugarCoffee();
        System.out.println("Cost: " + coffee.cost());
    }
}