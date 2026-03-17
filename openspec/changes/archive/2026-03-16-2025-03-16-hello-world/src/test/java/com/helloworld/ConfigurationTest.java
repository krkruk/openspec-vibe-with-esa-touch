package com.helloworld;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Configuration tests.
 *
 * Test ID: ST-005
 * Components: C-001
 * Requirements: SIR-003
 */
@SpringBootTest
@DisplayName("Configuration Tests")
class ConfigurationTest {

    @Value("${server.port}")
    private int serverPort;

    @Value("${spring.application.name}")
    private String applicationName;

    @Test
    @DisplayName("Server port should be configured")
    void shouldConfigureServerPort() {
        // Then
        assertThat(serverPort).isPositive();
    }

    @Test
    @DisplayName("Application name should be configured")
    void shouldConfigureApplicationName() {
        // Then
        assertThat(applicationName).isEqualTo("hello-world");
    }
}
