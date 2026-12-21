package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("singleton")
    public Notification emailNotification() {
        return new EmailNotification();
    }

    @Bean
    @Scope("prototype")
    public Notification whatsappNotification() {
        return new WhatsappNotification();
    }

    @Bean
    @Scope("singleton")
    public NotificationService emailNotificationService() {
        return new NotificationService(emailNotification());
    }

    @Bean
    @Scope("prototype")
    public NotificationService whatsappNotificationService() {
        return new NotificationService(whatsappNotification());
    }
}