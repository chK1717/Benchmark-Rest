package com.example;

import com.example.service.DataGeneratorService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DataGeneratorService dataGeneratorService;

    public DataInitializer(DataGeneratorService dataGeneratorService) {
        this.dataGeneratorService = dataGeneratorService;
    }

    @Override
    public void run(String... args) throws Exception {
        dataGeneratorService.generateData();
    }
}