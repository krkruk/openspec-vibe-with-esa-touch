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
