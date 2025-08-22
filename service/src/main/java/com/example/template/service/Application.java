/*
 * Copyright (c) 2025 Example Company Inc. All rights reserved.
 */
package com.example.template.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Main application entry point. */
@SpringBootApplication
public class Application {

    public Application() {
        // Default constructor for Spring Boot
    }

    /**
     * Runner
     * @param args command args
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
