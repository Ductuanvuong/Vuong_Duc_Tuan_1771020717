package com.example.orderprocessing.repository;

import java.util.Locale;

public class MySQLOrderRepository implements OrderRepository {
    @Override
    public void save(String orderId, double finalAmount) {
        System.out.printf(
                Locale.US,
                "[Database] Saved order %s with amount $%.2f to MySQL Database.%n",
                orderId,
                finalAmount
        );
    }
}
