/*
 * Copyright (c) 2025 Example Company Inc. All rights reserved.
 */
package com.example.template.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Startup event listener to display application status. */
@Component
public final class StartupListener {
    private static final Logger LOG = LoggerFactory.getLogger(StartupListener.class);

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        LOG.info(">> Java 21 Template Application started successfully!");
        LOG.info(">> Visit http://localhost:8080/ to see the application");
        LOG.info(">> Health check: http://localhost:8080/actuator/health");
        LOG.info(">> Application is ready to serve requests");
    }
}
