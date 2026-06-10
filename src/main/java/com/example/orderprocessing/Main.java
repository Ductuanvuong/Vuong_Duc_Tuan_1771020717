package com.example.orderprocessing;

import com.example.orderprocessing.discount.FixedDiscount;
import com.example.orderprocessing.discount.NoDiscount;
import com.example.orderprocessing.discount.PercentageDiscount;
import com.example.orderprocessing.notification.EmailNotificationService;
import com.example.orderprocessing.notification.SMSNotificationService;
import com.example.orderprocessing.repository.MySQLOrderRepository;
import com.example.orderprocessing.repository.OrderRepository;

public class Main {
    public static void main(String[] args) {
        OrderRepository repository = new MySQLOrderRepository();

        OrderProcessor percentageEmailOrderProcessor = new OrderProcessor(
                new PercentageDiscount(),
                repository,
                new EmailNotificationService()
        );
        percentageEmailOrderProcessor.processOrder("ORDER-A", 200.0);

        OrderProcessor fixedSmsOrderProcessor = new OrderProcessor(
                new FixedDiscount(),
                repository,
                new SMSNotificationService()
        );
        fixedSmsOrderProcessor.processOrder("ORDER-B", 120.0);

        OrderProcessor noDiscountEmailOrderProcessor = new OrderProcessor(
                new NoDiscount(),
                repository,
                new EmailNotificationService()
        );
        noDiscountEmailOrderProcessor.processOrder("ORDER-C", 80.0);
    }
}

