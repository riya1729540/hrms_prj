package org.example.task3;

import java.util.List;

public class Main {
    public static void printAreas(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + " area: " + shape.area());
        }
    }

    public static void main(String[] args) {
        System.out.println("Task 3: Liskov Substitution Principle (LSP)");
        List<Shape> shapes = List.of(
                new Rectangle(5.0, 4.0),
                new Square(5.0)
        );
        printAreas(shapes);
    }
}
