package com.helloworld.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Console output utility component.
 * Provides thread-safe console output functionality with logging.
 *
 * Component: C-002
 * Requirements: SFR-001, SIR-001, SQR-002
 */
@Component
public class ConsoleLogger {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsoleLogger.class);

    /**
     * Prints a message to standard output.
     * Thread-safe implementation.
     *
     * @param message The message to print
     */
    public void print(String message) {
        try {
            System.out.println(message);
            LOGGER.info("Console output: {}", message);
        } catch (Exception e) {
            LOGGER.error("Failed to print to console: {}", e.getMessage(), e);
        }
    }
}
