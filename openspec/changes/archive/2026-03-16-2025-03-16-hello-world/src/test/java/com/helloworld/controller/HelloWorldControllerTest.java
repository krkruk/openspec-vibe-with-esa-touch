package com.helloworld.controller;

import com.helloworld.model.GreetingResponse;
import com.helloworld.service.GreetingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

/**
 * Unit tests for HelloWorldController.
 *
 * Test ID: UT-003
 * Component: C-004
 * Requirements: SFR-002, SFR-003, SQR-002
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("HelloWorldController Unit Tests")
class HelloWorldControllerTest {

    @Mock
    private GreetingService greetingService;

    @InjectMocks
    private HelloWorldController controller;

    private GreetingResponse mockResponse;

    @BeforeEach
    void setUp() {
        mockResponse = new GreetingResponse("Hello World");
    }

    @Test
    @DisplayName("Should return 200 OK with Hello World message")
    void shouldReturnOkWithHelloWorld() {
        // Given
        when(greetingService.getGreeting()).thenReturn(mockResponse);

        // When
        ResponseEntity<String> response = controller.getHelloWorld();

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).isEqualTo("Hello World");
    }

    @Test
    @DisplayName("Should return 500 Internal Server Error when service throws exception")
    void shouldReturnInternalServerErrorOnException() {
        // Given
        when(greetingService.getGreeting()).thenThrow(new RuntimeException("Service error"));

        // When
        ResponseEntity<String> response = controller.getHelloWorld();

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).contains("Internal server error");
    }

    @Test
    @DisplayName("Should handle null service response gracefully")
    void shouldHandleNullServiceResponse() {
        // Given
        when(greetingService.getGreeting()).thenReturn(null);

        // When
        ResponseEntity<String> response = controller.getHelloWorld();

        // Then - When service returns null, trying to call toString() will throw NullPointerException
        // which is caught by the try-catch block, resulting in 500 status
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    @DisplayName("Should preserve message content from service")
    void shouldPreserveMessageContentFromService() {
        // Given
        String customMessage = "Custom Greeting";
        GreetingResponse customResponse = new GreetingResponse(customMessage);
        when(greetingService.getGreeting()).thenReturn(customResponse);

        // When
        ResponseEntity<String> response = controller.getHelloWorld();

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(customMessage);
    }
}
