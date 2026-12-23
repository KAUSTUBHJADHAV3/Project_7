package com.example.notification.service;

import org.springframework.stereotype.Component;

public class NotificationService {
    private final NotificationChannel notificationChannel;

    // Constructor injection: Spring supplies the required implementation.
    public NotificationService(NotificationChannel notificationChannel) {
        this.notificationChannel = notificationChannel;
    }

    public void sendNotification(String recipient, String message) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient cannot be empty");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        notificationChannel.send(recipient, message);
    }
}
