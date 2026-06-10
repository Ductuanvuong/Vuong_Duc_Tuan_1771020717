package com.example.orderprocessing.discount;

public class PercentageDiscount implements DiscountStrategy {
    private static final double DISCOUNT_RATE = 0.10;

    @Override
    public double applyDiscount(double amount) {
        return amount * (1.0 - DISCOUNT_RATE);
    }
}

