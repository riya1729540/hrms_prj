package org.example.task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task 2: Open/Closed Principle (OCP)");
        PriceCalculator calculator = new PriceCalculator();
        double price = 1000.0;

        System.out.printf("Regular price  : $%.2f%n", calculator.calculateFinalPrice(price, new RegularDiscount()));
        System.out.printf("Premium price  : $%.2f%n", calculator.calculateFinalPrice(price, new PremiumDiscount()));
        System.out.printf("Seasonal price : $%.2f%n", calculator.calculateFinalPrice(price, new SeasonalDiscount()));
    }
}
