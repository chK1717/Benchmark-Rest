package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        System.out.println("🚀 Starting Variant D - Spring Data REST Application");
        System.out.println("============================================================");
        SpringApplication.run(Application.class, args);
        System.out.println("✅ Variant D started successfully on http://localhost:8082");
        System.out.println("📚 HATEOAS endpoints available at root: http://localhost:8082/");
    }
}
