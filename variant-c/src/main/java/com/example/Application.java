package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        System.out.println("🚀 Starting Variant C - Spring MVC + Hibernate Application");
        System.out.println("============================================================");
        SpringApplication.run(Application.class, args);
        System.out.println("✅ Variant C started successfully on http://localhost:8081");
    }
}