package com.example.orderprocessing.notification;

public class SMSNotificationService implements NotificationService {
    @Override
    public void sendOrderProcessedNotification(String orderId) {
        System.out.println("[Notification] SMS Sent: Order " + orderId + " processed successfully!");
    }
}

