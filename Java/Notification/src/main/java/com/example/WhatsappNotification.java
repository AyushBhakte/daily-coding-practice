package com.example;

public class WhatsappNotification implements Notification {

    @Override
    public void notifyUser() {
        System.out.println("Notification Sent Via WhatsApp");
    }
}