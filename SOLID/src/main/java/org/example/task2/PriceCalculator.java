package org.example.task2;

public class PriceCalculator {
    public double calculateFinalPrice(double originalPrice, DiscountStrategy strategy) {
        return strategy.applyDiscount(originalPrice);
    }
}
