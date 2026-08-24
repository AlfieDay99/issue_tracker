package com.alfieday.issuetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Spring Boot application.
 *
 * <p>{@code @SpringBootApplication} combines configuration, auto-configuration
 * and component scanning. Because this class is in the root application package,
 * Spring automatically discovers controllers, services and configuration classes
 * in the child packages.</p>
 */
@SpringBootApplication
public class IssueTrackerApplication {

    public static void main(String[] args) {
        // Creates the Spring ApplicationContext and starts the embedded web server.
        SpringApplication.run(IssueTrackerApplication.class, args);
    }
}
