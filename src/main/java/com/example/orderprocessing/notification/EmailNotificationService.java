package com.example.orderprocessing.notification;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendOrderProcessedNotification(String orderId) {
        System.out.println("[Notification] Email Sent: Order " + orderId + " processed successfully!");
    }
}

