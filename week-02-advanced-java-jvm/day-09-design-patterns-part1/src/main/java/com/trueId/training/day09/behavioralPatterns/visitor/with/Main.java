package com.trueId.training.day09.behavioralPatterns.Visitor.with;

// With Visitor: new operations can be added without changing shape classes.
interface Shape {
    void accept(ShapeVisitor visitor);
}

class Circle implements Shape {
    final double radius = 2;
    public void accept(ShapeVisitor visitor) { visitor.visit(this); }
}

class Rectangle implements Shape {
    final double width = 3, height = 4;
    public void accept(ShapeVisitor visitor) { visitor.visit(this); }
}

interface ShapeVisitor {
    void visit(Circle circle);
    void visit(Rectangle rectangle);
}

class AreaVisitor implements ShapeVisitor {
    public void visit(Circle c) {
        System.out.println("Circle area: " + Math.PI * c.radius * c.radius);
    }
    public void visit(Rectangle r) {
        System.out.println("Rectangle area: " + r.width * r.height);
    }
}

public class Main {
    public static void main(String[] args) {
        ShapeVisitor area = new AreaVisitor();
        new Circle().accept(area);
        new Rectangle().accept(area);
    }
}
