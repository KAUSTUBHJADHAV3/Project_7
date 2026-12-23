package com.example.notification;

import com.example.notification.config.AppConfig;
import com.example.notification.service.NotificationService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class NotificationApplication {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            NotificationService notificationService =
                    context.getBean(NotificationService.class);

            notificationService.sendNotification(
                    "kaustubh@example.com",
                    "Your Spring Core DI project is running successfully!"
            );
        }
    }
}
