package com.example.notificationlab;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner
{
    private final NotificationService notificationService;
    private final NotificationSender notificationSender;
    private final SingletonBean singletonBean;
    private final ObjectProvider<PrototypeBean> prototypeProvider;

    public DemoRunner(
            NotificationService notificationService,
            NotificationSender notificationSender,
            SingletonBean singletonBean,
            ObjectProvider<PrototypeBean> prototypeProvider) {

        this.notificationService = notificationService;
        this.notificationSender = notificationSender;
        this.singletonBean = singletonBean;
        this.prototypeProvider = prototypeProvider;
    }

    @Override
    public void run(String... args)
    {

        System.out.println("\n--- Notification Test ---");
        notificationService.sendMessage("Your OTP is 123456");
        System.out.println("\n--- Primary Annotation Test ---");
        notificationSender.sendNotification("Welcome User");
        System.out.println("\n--- Singleton Scope Test ---");
        SingletonBean s1 = singletonBean;
        SingletonBean s2 = singletonBean;
        System.out.println("Singleton 1: " + System.identityHashCode(s1));
        System.out.println("Singleton 2: " + System.identityHashCode(s2));
        System.out.println("Same Object: " + (s1 == s2));
        System.out.println("\n--- Prototype Scope Test ---");
        PrototypeBean p1 = prototypeProvider.getObject();
        PrototypeBean p2 = prototypeProvider.getObject();
        System.out.println("Prototype 1: " + System.identityHashCode(p1));
        System.out.println("Prototype 2: " + System.identityHashCode(p2));
        System.out.println("Same Object: " + (p1 == p2));
    }
}