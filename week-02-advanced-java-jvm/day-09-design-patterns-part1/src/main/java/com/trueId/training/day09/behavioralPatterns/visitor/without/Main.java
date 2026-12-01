package com.trueId.training.day09.behavioralPatterns.Visitor.without;

// Without Visitor: every operation requires type checks in client code.
interface Shape {}
class Circle implements Shape { double radius = 2; }
class Rectangle implements Shape { double width = 3, height = 4; }

public class Main {
    static double area(Shape shape) {
        if (shape instanceof Circle c) return Math.PI * c.radius * c.radius;
        if (shape instanceof Rectangle r) return r.width * r.height;
        throw new IllegalArgumentException("Unknown shape");
    }

    public static void main(String[] args) {
        System.out.println(area(new Circle()));
        System.out.println(area(new Rectangle()));
    }
}
