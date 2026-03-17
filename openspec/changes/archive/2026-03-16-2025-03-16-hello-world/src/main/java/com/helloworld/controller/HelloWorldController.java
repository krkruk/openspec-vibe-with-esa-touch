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
     * @return ResponseEntity with greeting message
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
