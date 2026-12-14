package com.example.notificationlab;

import org.springframework.stereotype.Component;

@Component("smsNotificationSender")
public class SmsNotificationSender implements NotificationSender
{
    @Override
    public void sendNotification(String message)
    {
        System.out.println("SMS Notification: " + message);
    }
}