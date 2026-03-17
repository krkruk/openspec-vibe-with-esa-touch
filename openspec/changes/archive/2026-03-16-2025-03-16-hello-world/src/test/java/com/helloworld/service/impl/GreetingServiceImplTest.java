package com.helloworld.service.impl;

import com.helloworld.model.GreetingResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for GreetingServiceImpl.
 *
 * Test ID: UT-002
 * Component: C-004
 * Requirements: SFR-003
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("GreetingServiceImpl Unit Tests")
class GreetingServiceImplTest {

    private GreetingServiceImpl greetingService;

    @BeforeEach
    void setUp() {
        greetingService = new GreetingServiceImpl();
    }

    @Test
    @DisplayName("Should return greeting response with 'Hello World' message")
    void shouldReturnHelloWorldMessage() {
        // When
        GreetingResponse response = greetingService.getGreeting();

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getMessage()).isEqualTo("Hello World");
        assertThat(response.toString()).isEqualTo("Hello World");
    }

    @Test
    @DisplayName("Should return consistent message on multiple calls")
    void shouldReturnConsistentMessage() {
        // When
        GreetingResponse response1 = greetingService.getGreeting();
        GreetingResponse response2 = greetingService.getGreeting();

        // Then
        assertThat(response1.getMessage()).isEqualTo(response2.getMessage());
    }
}
