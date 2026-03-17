package com.helloworld;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for application startup.
 *
 * Test ID: IT-001
 * Components: C-001, C-002
 * Requirements: SFR-001, SFR-004, SPR-001
 */
@SpringBootTest
@DisplayName("Application Startup Integration Tests")
class ApplicationStartupTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    @DisplayName("Application context should load successfully")
    void shouldLoadApplicationContext() {
        // Then
        assertThat(applicationContext).isNotNull();
    }

    @Test
    @DisplayName("Should load all required beans")
    void shouldLoadRequiredBeans() {
        // Then
        assertThat(applicationContext.containsBean("helloWorldApplication")).isTrue();
        assertThat(applicationContext.containsBean("helloWorldController")).isTrue();
        assertThat(applicationContext.containsBean("greetingServiceImpl")).isTrue();
        assertThat(applicationContext.containsBean("consoleLogger")).isTrue();
        assertThat(applicationContext.containsBean("applicationStartupListener")).isTrue();
    }

    @Test
    @DisplayName("Application should start without errors")
    void shouldStartWithoutErrors() {
        // Then - If we reach here, application started successfully
        // Check that required beans are active
        assertThat(applicationContext.getBean("helloWorldController")).isNotNull();
        assertThat(applicationContext.getBean("greetingServiceImpl")).isNotNull();
    }
}
