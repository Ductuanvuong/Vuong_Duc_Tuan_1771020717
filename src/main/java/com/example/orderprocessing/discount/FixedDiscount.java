package com.example.orderprocessing.discount;

public class FixedDiscount implements DiscountStrategy {
    private static final double DISCOUNT_AMOUNT = 50.0;

    @Override
    public double applyDiscount(double amount) {
        return Math.max(0.0, amount - DISCOUNT_AMOUNT);
    }
}

