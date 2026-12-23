package com.example.notification.service.impl;

import com.example.notification.service.NotificationChannel;

public class SmsNotification implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient);
        System.out.println("[SMS] Message: " + message);
        System.out.println("[SMS] Notification sent successfully.\n");
    }
}
