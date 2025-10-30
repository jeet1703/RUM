package com.yourcompany.rum;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class RumCollectorApp {
    public static void main(String[] args) {
        SpringApplication.run(RumCollectorApp.class, args);
    }
}


