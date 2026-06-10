package com.example.orderprocessing.repository;

public interface OrderRepository {
    void save(String orderId, double finalAmount);
}

