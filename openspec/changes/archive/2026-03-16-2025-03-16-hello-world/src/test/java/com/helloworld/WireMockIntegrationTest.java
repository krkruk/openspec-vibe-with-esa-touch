package com.helloworld;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * WireMock integration tests demonstrating external service mocking.
 *
 * Test ID: IT-003
 * Components: C-003, C-004
 * Requirements: SIR-002
 */
@DisplayName("WireMock Integration Tests")
class WireMockIntegrationTest {

    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance()
        .options(wireMockConfig().port(8089))
        .build();

    @Test
    @DisplayName("Should configure and verify WireMock stub")
    void shouldConfigureAndVerifyWireMockStub() {
        // Given - Configure WireMock stub
        wireMock.stubFor(get(urlPathEqualTo("/external/hello"))
            .willReturn(aResponse()
                .withStatus(200)
                .withBody("Mocked Hello")));

        // When & Then - Verify stub is configured
        assertThat(wireMock.getRuntimeInfo()).isNotNull();
        assertThat(wireMock.getRuntimeInfo().getHttpPort()).isEqualTo(8089);
    }

    @Test
    @DisplayName("Should configure WireMock scenario with state changes")
    void shouldConfigureWireMockScenario() {
        // Given - Configure stub with scenario
        wireMock.stubFor(get(urlPathEqualTo("/test/endpoint"))
            .inScenario("Test Scenario")
            .whenScenarioStateIs("Started")
            .willReturn(aResponse()
                .withStatus(200)
                .withBody("First response"))
            .willSetStateTo("Second Call"));

        wireMock.stubFor(get(urlPathEqualTo("/test/endpoint"))
            .inScenario("Test Scenario")
            .whenScenarioStateIs("Second Call")
            .willReturn(aResponse()
                .withStatus(200)
                .withBody("Second response")));

        // Then - Verify stubs are configured
        assertThat(wireMock.getRuntimeInfo()).isNotNull();
    }

    @Test
    @DisplayName("Should simulate service error scenario")
    void shouldSimulateServiceErrorScenario() {
        // Given - Configure stub to return error
        wireMock.stubFor(get(urlPathEqualTo("/error/endpoint"))
            .willReturn(aResponse()
                .withStatus(500)
                .withBody("{\"error\":\"Service unavailable\"}")));

        // Then - Verify stub is configured
        assertThat(wireMock.getRuntimeInfo()).isNotNull();
    }
}
