/*
 * Copyright (c) 2025 Example Company Inc. All rights reserved.
 */
package com.example.template.service;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Simple health and status controller. */
@RestController
public final class HealthController {

    @GetMapping("/")
    public Map<String, Object> index() {
        return Map.of(
                "message", "Java 21 Template Application is running successfully!",
                "timestamp", Instant.now().toString(),
                "status", "UP");
    }

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
                "application", "java-multimodule-template",
                "status", "healthy",
                "message", "Application started successfully");
    }
}
