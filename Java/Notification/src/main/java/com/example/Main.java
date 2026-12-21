package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext config =
                new AnnotationConfigApplicationContext(AppConfig.class);

        NotificationService email =
                config.getBean("emailNotificationService",
                        NotificationService.class);

        email.sendNotification();

        NotificationService wp =
                config.getBean("whatsappNotificationService",
                        NotificationService.class);

        NotificationService wp2 =
                config.getBean("whatsappNotificationService",
                        NotificationService.class);

        System.out.println(wp == wp2);

        wp.sendNotification();
        wp2.sendNotification();

        config.close();
    }
}