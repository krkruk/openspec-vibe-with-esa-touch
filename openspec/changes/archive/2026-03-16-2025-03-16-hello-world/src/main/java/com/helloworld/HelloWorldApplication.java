package com.helloworld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * Responsible for application bootstrap and lifecycle management.
 *
 * Component: C-001
 * Requirements: SFR-001, SFR-004, SFR-005, SPR-001, SQR-003
 */
@SpringBootApplication
public class HelloWorldApplication {

    /**
     * Main entry point for the application.
     *
     * @param args Command line arguments (unused in this implementation)
     */
    public static void main(String[] args) {
        SpringApplication.run(HelloWorldApplication.class, args);
    }
}
