package com.example.orderprocessing;

import com.example.orderprocessing.discount.DiscountStrategy;
import com.example.orderprocessing.notification.NotificationService;
import com.example.orderprocessing.repository.OrderRepository;

import java.util.Locale;
import java.util.Objects;

public class OrderProcessor {
    private final DiscountStrategy discountStrategy;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderProcessor(
            DiscountStrategy discountStrategy,
            OrderRepository orderRepository,
            NotificationService notificationService
    ) {
        this.discountStrategy = Objects.requireNonNull(discountStrategy, "discountStrategy must not be null");
        this.orderRepository = Objects.requireNonNull(orderRepository, "orderRepository must not be null");
        this.notificationService = Objects.requireNonNull(notificationService, "notificationService must not be null");
    }

    public void processOrder(String orderId, double amount) {
        validateOrder(orderId, amount);

        double finalAmount = discountStrategy.applyDiscount(amount);

        System.out.println("--- Processing Order: " + orderId + " ---");
        System.out.printf(Locale.US, "Original amount: $%.2f%n", amount);
        System.out.printf(Locale.US, "Final amount calculated: $%.2f%n", finalAmount);

        orderRepository.save(orderId, finalAmount);
        notificationService.sendOrderProcessedNotification(orderId);
        System.out.println();
    }

    private void validateOrder(String orderId, double amount) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("orderId must not be blank");
        }

        if (amount < 0.0) {
            throw new IllegalArgumentException("amount must not be negative");
        }
    }
}
