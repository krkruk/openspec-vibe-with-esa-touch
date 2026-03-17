package com.helloworld.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Unit tests for ConsoleLogger.
 *
 * Test ID: UT-001
 * Component: C-002
 * Requirements: SFR-001, SIR-001, SQR-002
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("ConsoleLogger Unit Tests")
class ConsoleLoggerTest {

    private ConsoleLogger consoleLogger;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        consoleLogger = new ConsoleLogger();
        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    @DisplayName("Should print message to console")
    void shouldPrintMessageToConsole() {
        // Given
        String message = "Hello World";

        // When
        consoleLogger.print(message);

        // Then
        String output = outputStream.toString().trim();
        assertThat(output).contains(message);
    }

    @Test
    @DisplayName("Should print empty string without error")
    void shouldPrintEmptyString() {
        // Given
        String message = "";

        // When
        consoleLogger.print(message);

        // Then
        // Should not throw exception
        String output = outputStream.toString();
        assertThat(output).isNotNull();
    }

    @Test
    @DisplayName("Should handle null message gracefully")
    void shouldHandleNullMessage() {
        // Given
        String message = null;

        // When & Then
        // Should not throw exception
        assertDoesNotThrow(() -> consoleLogger.print(message));
    }

    @Test
    @DisplayName("Should print multiple messages")
    void shouldPrintMultipleMessages() {
        // Given
        String message1 = "First message";
        String message2 = "Second message";

        // When
        consoleLogger.print(message1);
        consoleLogger.print(message2);

        // Then
        String output = outputStream.toString();
        assertThat(output).contains(message1);
        assertThat(output).contains(message2);
    }
}
