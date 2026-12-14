package com.example.notificationlab;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService
{

    private final NotificationSender notificationSender;

    public NotificationService(
            @Qualifier("smsNotificationSender")
            NotificationSender notificationSender) {

        this.notificationSender = notificationSender;
    }

    @PostConstruct
    public void init()
    {
        System.out.println("NotificationService bean initialized");
    }

    public void sendMessage(String message)
    {
        notificationSender.sendNotification(message);
    }

    @PreDestroy
    public void destroy()
    {
        System.out.println("NotificationService bean destroyed");
    }
}