/*
 * Copyright (c) 2025 Palantir Technologies Inc. All rights reserved.
 */
package com.palantir.template.service;

import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Main application entry point. */
@SpringBootApplication
public final class Application {

    private Application() {
        // Private constructor to prevent instantiation
    }

    public static void main(String[] args) {
        //        SpringApplication.run(Application.class, args);
        System.out.println("Hello Friend");
    }
}
