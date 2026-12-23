package com.example.notification.config;

import com.example.notification.service.NotificationService;
import com.example.notification.service.impl.EmailNotification;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {

    @Bean
    @Primary
    public EmailNotification emailNotification() {
        return new EmailNotification();
    }

    @Bean
    public NotificationService notificationService(EmailNotification emailNotification) {
        return new NotificationService(emailNotification);
    }
}
