package com.example.dronezb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DronezbApplication {
    public static void main(String[] args) {
        SpringApplication.run(DronezbApplication.class, args);
    }
}