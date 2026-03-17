package com.helloworld;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests for Hello World application.
 *
 * Test ID: IT-004
 * Components: All
 * Requirements: SFR-002, SFR-003, SIR-002
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Hello World Integration Tests")
class HelloWorldIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /hello-world should return 200 OK with 'Hello World'")
    void shouldReturnHelloWorldOnGetRequest() throws Exception {
        // When & Then
        mockMvc.perform(get("/hello-world"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Hello World")));
    }

    @Test
    @DisplayName("GET /hello-world should return plain text content type")
    void shouldReturnPlainTextContentType() throws Exception {
        // When & Then
        mockMvc.perform(get("/hello-world"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith("text/plain"));
    }

    @Test
    @DisplayName("GET /invalid should return 404 Not Found")
    void shouldReturnNotFoundForInvalidPath() throws Exception {
        // When & Then
        mockMvc.perform(get("/invalid"))
            .andExpect(status().isNotFound());
    }
}
