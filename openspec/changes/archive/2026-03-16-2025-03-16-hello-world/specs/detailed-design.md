# Hello World Software - Detailed Design

## Document Information

| Field | Value |
|-------|-------|
| Document Title | Detailed Design Specification (Gradle Build System) |
| Project | Hello World Software |
| Phase | Design & Implementation Engineering |
| Date | 2025-03-16 |
| Status | Draft |
| Baseline | TBD |

## 1. Introduction

### 1.1 Purpose

This document provides detailed design specifications for the Hello World software components, defining the implementation approach, class structures, algorithms, and data flow for each software item.

### 1.2 Scope

This specification covers:
- Detailed class and method design
- Implementation algorithms
- Data structures and flow
- Exception handling design
- Configuration management
- Logging strategy

### 1.3 Design Principles

The design follows these principles:
- Separation of concerns
- Dependency inversion
- Single responsibility
- Open/Closed principle
- Spring Boot best practices

## 2. Technology Stack

### 2.1 Updated Technology Stack

| Component | Technology | Version | Purpose |
|-----------|------------|---------|---------|
| Runtime | OpenJDK | 21+ (LTS) | Java runtime environment |
| Framework | Spring Boot | 3.3.0 | Application framework |
| Web Server | Tomcat (embedded) | 10.1.x | HTTP server |
| API Documentation | SpringDoc OpenAPI | 2.3.0 | OpenAPI integration |
| Build Tool | Gradle | 9.0 | Build and dependency management |
| Unit Testing | JUnit 5 | 5.10.1 | Unit testing framework |
| Mocking | Mockito | 5.8.0 | Mock object framework |
| Integration Testing | WireMock | 3.5.2 | HTTP service mocking |

### 2.2 Package Structure

```
com.helloworld
├── HelloWorldApplication.java          # Spring Boot main class
├── config
│   └── OpenApiConfig.java              # OpenAPI configuration
├── controller
│   └── HelloWorldController.java       # REST controller
├── service
│   ├── GreetingService.java            # Business logic interface
│   └── impl
│       └── GreetingServiceImpl.java     # Business logic implementation
├── model
│   └── GreetingResponse.java           # Response model
└── util
    └── ConsoleLogger.java              # Console output utility
```

## 3. Component Detailed Design

### 3.1 Main Application (C-001)

#### 3.1.1 Class: HelloWorldApplication

```java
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
```

**Design Decisions:**
- Use Spring Boot's `@SpringBootApplication` for auto-configuration
- Standard Spring Boot main method for application startup
- Configuration via `application.yml` (Spring Boot convention)

#### 3.1.2 Class: ApplicationStartupListener

```java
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
```

**Design Decisions:**
- Use Spring's event mechanism for startup notification
- Delegates console output to utility component
- Separates concerns between application startup and console output

### 3.2 Console Output Handler (C-002)

#### 3.2.1 Class: ConsoleLogger

```java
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
```

**Design Decisions:**
- SLF4J logger for structured logging
- Exception handling for robustness
- Thread-safe via synchronized System.out
- Single responsibility - only handles console output

### 3.3 HTTP Server Component (C-003)

#### 3.3.1 Overview

The HTTP server component is provided by Spring Boot's embedded Tomcat server.
Configuration is managed through Spring's `application.yml`.

#### 3.3.2 Configuration: ServerProperties

Managed via Spring Boot auto-configuration:
- Server port: Configurable via `server.port` property
- Thread pool: Configured via `server.tomcat.threads` properties
- Graceful shutdown: Enabled via `server.shutdown` property

### 3.4 Hello World Endpoint Handler (C-004)

#### 3.4.1 Class: HelloWorldController

```java
package com.helloworld.controller;

import com.helloworld.model.GreetingResponse;
import com.helloworld.service.GreetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * REST controller for Hello World endpoint.
 * Handles GET requests to /hello-world.
 *
 * Component: C-004
 * Requirements: SFR-002, SFR-003, SQR-002
 * OpenAPI Operation ID: getHelloWorld
 */
@Controller
@RequestMapping
@Tag(name = "Greeting", description = "Greeting operations")
public class HelloWorldController {

    private final GreetingService greetingService;

    public HelloWorldController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    /**
     * Handles GET request to /hello-world.
     * Returns Hello World message as plain text.
     *
     * OpenAPI Operation ID: getHelloWorld
     *
     * @return ResponseEntity with greeting message as plain text
     */
    @Operation(
        operationId = "getHelloWorld",
        summary = "Get Hello World message",
        description = "Returns a simple Hello World message"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful response"),
        @ApiResponse(responseCode = "405", description = "Method not allowed"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(
        value = "/hello-world",
        produces = MediaType.TEXT_PLAIN_VALUE
    )
    @ResponseBody
    public ResponseEntity<String> getHelloWorld() {
        try {
            GreetingResponse response = greetingService.getGreeting();
            return ResponseEntity.ok(response.toString());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body("Internal server error: " + e.getMessage());
        }
    }
}
```

**Design Decisions:**
- Uses `@Controller` annotation (as specified)
- Returns `ResponseEntity` for proper HTTP status control
- `@ResponseBody` for response serialization
- Dependency injection of service layer
- Exception handling for robustness

#### 3.4.2 Interface: GreetingService

```java
package com.helloworld.service;

/**
 * Service interface for greeting operations.
 * Provides abstraction for business logic.
 */
public interface GreetingService {

    /**
     * Gets the greeting message.
     *
     * @return GreetingResponse containing the message
     */
    GreetingResponse getGreeting();
}
```

#### 3.4.3 Class: GreetingServiceImpl

```java
package com.helloworld.service.impl;

import com.helloworld.model.GreetingResponse;
import com.helloworld.service.GreetingService;
import org.springframework.stereotype.Service;

/**
 * Implementation of GreetingService.
 * Business logic for greeting operations.
 *
 * Component: C-004
 * Requirements: SFR-003
 */
@Service
public class GreetingServiceImpl implements GreetingService {

    private static final String DEFAULT_GREETING = "Hello World";

    @Override
    public GreetingResponse getGreeting() {
        return new GreetingResponse(DEFAULT_GREETING);
    }
}
```

**Design Decisions:**
- Service layer for business logic separation
- Interface-based design for testability
- Spring `@Service` annotation for component scanning
- Constant for greeting message (extensible for future changes)

#### 3.4.4 Class: GreetingResponse

```java
package com.helloworld.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response model for greeting endpoint.
 * Contains the greeting message.
 */
public class GreetingResponse {

    @JsonProperty("message")
    private final String message;

    /**
     * Constructs a GreetingResponse.
     *
     * @param message The greeting message
     */
    public GreetingResponse(String message) {
        this.message = message;
    }

    /**
     * Gets the message.
     *
     * @return The greeting message
     */
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}
```

**Design Decisions:**
- Plain Java object for response data
- Jackson annotations for JSON serialization
- `toString()` override for plain text response
- Immutable design (final field)

### 3.5 OpenAPI Configuration

#### 3.5.1 Class: OpenApiConfig

```java
package com.helloworld.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration.
 * Configures API documentation generation.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Hello World API")
                .version("1.0.0")
                .description("Simple REST API for Hello World demonstration")
                .contact(new Contact()
                    .name("ESA Software Spec")
                    .email("support@esa.example.com"))
                .license(new License()
                    .name("MIT License")
                    .url("https://opensource.org/licenses/MIT")));
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
            .group("greeting")
            .pathsToMatch("/hello-world/**")
            .build();
    }
}
```

**Design Decisions:**
- Configuration class for OpenAPI customization
- Groups API endpoints for better organization
- Uses SpringDoc's auto-generated documentation from annotations

## 3.6 Build Configuration

### 3.6.1 Gradle Build File (build.gradle)

```groovy
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.3.0'
    id 'io.spring.dependency-management' version '1.1.4'
}

group = 'com.helloworld'
version = '1.0.0'

java {
    sourceCompatibility = '21'
}

repositories {
    mavenCentral()
}

dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation "org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0"

    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testImplementation "org.junit.jupiter:junit-jupiter:5.10.1"
    testRuntimeOnly "org.junit.platform:junit-platform-launcher"
    testImplementation "org.mockito:mockito-core:5.8.0"
    testImplementation "org.mockito:mockito-junit-jupiter:5.8.0"
    testImplementation "org.wiremock:wiremock-standalone:3.5.2"
    testImplementation "org.assertj:assertj-core:3.24.2"
}

tasks.named('test') {
    useJUnitPlatform()

    // Configure test logging
    testLogging {
        events "passed", "skipped", "failed"
        exceptionFormat "full"
        showStandardStreams = false
    }

    // Set JVM arguments for tests
    jvmArgs '-Xmx512m', '-Xms256m'
}
```

### 3.6.2 Gradle Wrapper

The project uses the Gradle wrapper to ensure consistent build execution across different environments:

- **Wrapper Version:** Gradle 9.0
- **Scripts:** `gradlew` (Unix/Linux/macOS), `gradlew.bat` (Windows)
- **Configuration:** `gradle/wrapper/gradle-wrapper.properties`

### 3.6.3 Common Gradle Commands

| Command | Description |
|---------|-------------|
| `./gradlew build` | Compile, test, and build the application |
| `./gradlew test` | Run all unit and integration tests |
| `./gradlew bootRun` | Run the Spring Boot application |
| `./gradlew bootJar` | Build the executable JAR file |
| `./gradlew clean` | Clean the build output |
| `./gradlew tasks` | List all available Gradle tasks |

**Design Decisions:**
- Gradle wrapper for consistent build environment
- Spring Boot Gradle plugin for dependency management
- JUnit 5 platform integration via Gradle
- Separate test configuration for clean test isolation

## 4. Data Flow

### 4.1 Startup Flow

```
[main()] -> SpringApplication.run()
         -> Spring context initialization
         -> Bean creation (all @Component, @Service, @Controller)
         -> ApplicationReadyEvent
         -> ApplicationStartupListener.onApplicationReady()
         -> ConsoleLogger.print("Hello World")
         -> System.out.println("Hello World")
```

### 4.2 Request Processing Flow

```
[Client Request: GET /hello-world]
         -> Tomcat accepts connection
         -> DispatcherServlet routes request
         -> HelloWorldController.getHelloWorld()
         -> GreetingService.getGreeting()
         -> GreetingServiceImpl.getGreeting()
         -> new GreetingResponse("Hello World")
         -> response.toString() (returns "Hello World")
         -> ResponseEntity.ok(response.toString())
         -> HTTP 200 OK + "Hello World" (text/plain)
         -> [Client Response]
```

### 4.3 Graceful Shutdown Flow

```
[Shutdown Signal]
         -> Spring Boot shutdown hook
         -> Server graceful shutdown
         -> Existing requests complete
         -> New requests rejected
         -> Context close
         -> Bean destruction
         -> [Application Exit]
```

## 5. Exception Handling Strategy

### 5.1 Exception Categories

| Category | Example | Handling Strategy |
|----------|---------|------------------|
| Validation | Invalid request method | Return 405 Method Not Allowed |
| Runtime | NullPointerException | Log error, return 500 |
| Configuration | Port in use | Log error, exit application |
| I/O | Console output failure | Log error, continue operation |

### 5.2 Exception Hierarchy

```
Exception (Java)
├── RuntimeException
│   ├── IllegalArgumentException
│   └── NullPointerException
└── IOException
    └── ConsoleOutputException (custom, if needed)
```

### 5.3 Error Response Format

Since the endpoint returns plain text, error responses are also returned as plain text:

```
Internal server error: <error message>
```

## 6. Logging Strategy

### 6.1 Logging Levels

| Level | Use Case | Example |
|-------|----------|---------|
| ERROR | Errors requiring attention | Failed to start server |
| WARN | Potential issues | Port configuration using default |
| INFO | Significant events | Application started successfully |
| DEBUG | Detailed information | Request processing details |
| TRACE | Very detailed info | (not used in this simple app) |

### 6.2 Logger Configuration

```yaml
logging:
  level:
    root: INFO
    com.helloworld: DEBUG
```

### 6.3 Logging Points

| Component | Log Event | Level |
|-----------|-----------|-------|
| ApplicationStartupListener | Greeting printed | INFO |
| ConsoleLogger | Console output success | INFO |
| ConsoleLogger | Console output failure | ERROR |
| GreetingServiceImpl | Greeting requested | DEBUG |
| HelloWorldController | Request received | DEBUG |
| HelloWorldController | Request processing error | ERROR |

## 7. Technical Budget Analysis

### 7.1 Memory Budget

| Component | Code Memory | Data Memory | Total |
|-----------|-------------|-------------|-------|
| Main Application | ~50 KB | ~100 KB | ~150 KB |
| Console Handler | ~5 KB | ~1 KB | ~6 KB |
| HTTP Server | ~2 MB | ~500 KB | ~2.5 MB |
| Endpoint Handler | ~20 KB | ~10 KB | ~30 KB |
| **Total** | **~2.08 MB** | **~611 KB** | **~2.69 MB** |

**Allocation:** 64 MB heap (well within budget)

### 7.2 CPU (PU) Budget

| Operation | WCET (ms) | Frequency | Load |
|-----------|-----------|-----------|------|
| Configuration parsing | 10 | 1 (startup) | Negligible |
| Component initialization | 50 | 1 (startup) | Negligible |
| HTTP server startup | 200 | 1 (startup) | Negligible |
| Console output | 5 | 1 (startup) | Negligible |
| Request handling | 10 | As needed | <1% |

**Allocation:** Well within CPU capacity

## 8. Security Considerations

### 8.1 Security Posture

For this demonstration application:
- No authentication required
- No authorization required
- No sensitive data handling
- Input validation via Spring framework

### 8.2 Security Best Practices

Even for this simple app:
- Use HTTPS in production
- Validate all input (done by Spring)
- Log security events (not applicable here)
- Keep dependencies updated

## 9. Testing Strategy

### 9.1 Unit Testing

Unit tests use JUnit 5 and Mockito for isolated component testing:

| Test Class | Component | Mock Dependencies |
|------------|-----------|-------------------|
| ConsoleLoggerTest | ConsoleLogger | None |
| GreetingServiceImplTest | GreetingServiceImpl | None |
| HelloWorldControllerTest | HelloWorldController | GreetingService |

### 9.2 Integration Testing

Integration tests use Spring Boot test context and WireMock for external service simulation:

| Test Class | Scope | Test Framework |
|------------|-------|----------------|
| ApplicationStartupTest | Application startup | SpringBootTest |
| HelloWorldIntegrationTest | Endpoint behavior | MockMvc, WireMock |
| ConfigurationTest | Port configuration | SpringBootTest |

### 9.3 Test Coverage Goals

| Component | Target Coverage |
|-----------|-----------------|
| Controllers | 90% |
| Services | 90% |
| Utilities | 80% |
| Overall | 85% |

## 10. Deployment Considerations

### 10.1 Build Artifact

- Type: Executable JAR (generated via `./gradlew bootJar`)
- Size: ~20-30 MB
- Includes embedded Tomcat
- Output location: `build/libs/hello-world-1.0.0.jar`

### 10.1.1 Build Process

The Gradle build process follows this sequence:
```
./gradlew build
  -> clean
  -> compileJava
  -> processResources
  -> compileTestJava
  -> test (unit and integration tests)
  -> bootJar (executable JAR)
```

### 10.2 Runtime Requirements

| Requirement | Minimum | Recommended |
|-------------|----------|--------------|
| JDK Version | 21 LTS | 21 LTS |
| Heap Memory | 64 MB | 256 MB |
| CPU | Single core | Dual core |
| Disk Space | 50 MB | 100 MB |

### 10.3 Configuration

Configuration via:
1. `application.yml` (default)
2. Environment variables (`HELLO_WORLD_PORT`)
3. Command-line arguments (Spring Boot support)

## 11. Requirements Traceability

### 11.1 Design to Requirements Traceability

| Component | Requirement | Design Element |
|-----------|-------------|----------------|
| C-001 | SFR-001 | ApplicationStartupListener |
| C-001 | SFR-004 | Spring Boot auto-configuration |
| C-001 | SFR-005 | server.shutdown: graceful |
| C-002 | SFR-001, SIR-001 | ConsoleLogger |
| C-004 | SFR-002 | @GetMapping("/hello-world") |
| C-004 | SFR-003 | GreetingResponse |
| All | SQR-001 | Java conventions, package structure |
| All | SQR-002 | try-catch blocks, logging |
| All | SQR-003 | Spring context lifecycle |

## Appendix A: Class Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                    HelloWorldApplication                     │
└─────────────────────────────────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│               ApplicationStartupListener                     │
├─────────────────────────────────────────────────────────────┤
│ - consoleLogger: ConsoleLogger                              │
├─────────────────────────────────────────────────────────────┤
│ + onApplicationReady(event: ApplicationReadyEvent): void   │
└─────────────────────────────────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│                    ConsoleLogger                            │
├─────────────────────────────────────────────────────────────┤
│ - LOGGER: Logger                                           │
├─────────────────────────────────────────────────────────────┤
│ + print(message: String): void                              │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                 HelloWorldController                        │
├─────────────────────────────────────────────────────────────┤
│ - greetingService: GreetingService                          │
├─────────────────────────────────────────────────────────────┤
│ + getHelloWorld(): ResponseEntity<GreetingResponse>          │
└─────────────────────────────────────────────────────────────┘
                           │
                           ▼
                    ┌──────┴──────┐
                    │             │
                    ▼             ▼
┌──────────────────────────┐   ┌──────────────────────────────┐
│    <<interface>>        │   │      GreetingServiceImpl    │
│    GreetingService      │   ├──────────────────────────────┤
├──────────────────────────┤   │ + getGreeting(): GreetingResponse │
│ + getGreeting(): ...    │   └──────────────────────────────┘
└──────────────────────────┘
                    │
                    ▼
┌─────────────────────────────────────────────────────────────┐
│                   GreetingResponse                          │
├─────────────────────────────────────────────────────────────┤
│ - message: String                                           │
├─────────────────────────────────────────────────────────────┤
│ + getMessage(): String                                      │
└─────────────────────────────────────────────────────────────┘
```

## Appendix B: Sequence Diagram

```mermaid
sequenceDiagram
    participant Client
    participant Tomcat
    participant DispatcherServlet
    participant Controller
    participant Service
    participant Console
    participant Stdout

    Client->>Tomcat: GET /hello-world
    Tomcat->>DispatcherServlet: Forward request
    DispatcherServlet->>Controller: getHelloWorld()
    Controller->>Service: getGreeting()
    Service-->>Controller: GreetingResponse("Hello World")
    Controller-->>DispatcherServlet: ResponseEntity(200, response)
    DispatcherServlet-->>Tomcat: HTTP Response
    Tomcat-->>Client: 200 OK "Hello World"

    Note over Client,Stdout: Parallel startup flow:
    ApplicationReadyEvent->>Console: print("Hello World")
    Console->>Stdout: "Hello World"
```
