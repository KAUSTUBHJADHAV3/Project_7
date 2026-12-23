package com.example.notification.service.impl;

import com.example.notification.service.NotificationChannel;

public class EmailNotification implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL] To: " + recipient);
        System.out.println("[EMAIL] Message: " + message);
        System.out.println("[EMAIL] Notification sent successfully.\n");
    }
}
