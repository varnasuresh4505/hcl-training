package com.example.springbootfundamentals.controller;

import com.example.springbootfundamentals.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController
{

    private final AppProperties appProperties;

    public HomeController(AppProperties appProperties)
    {
        this.appProperties = appProperties;
    }

    @GetMapping("/")
    public String home()
    {
        return "Application Name: " + appProperties.getName()
                + "\nWelcome Message: " + appProperties.getWelcomeMessage()
                + "\nMaximum Users: " + appProperties.getMaxUsers();
    }
}