package com.helloworld.listener;

import com.helloworld.util.ConsoleLogger;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Application startup listener.
 * Prints "Hello World" to console when application is ready.
 *
 * Component: C-001
 * Requirements: SFR-001, SIR-001
 */
@Component
public class ApplicationStartupListener {

    private final ConsoleLogger consoleLogger;

    public ApplicationStartupListener(ConsoleLogger consoleLogger) {
        this.consoleLogger = consoleLogger;
    }

    /**
     * Event handler for ApplicationReadyEvent.
     * Prints greeting message to console.
     */
    @EventListener
    public void onApplicationReady(ApplicationReadyEvent event) {
        consoleLogger.print("Hello World");
    }
}
