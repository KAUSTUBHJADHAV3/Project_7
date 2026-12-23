package com.example.notification.service;

public interface NotificationChannel {
    void send(String recipient, String message);
}
