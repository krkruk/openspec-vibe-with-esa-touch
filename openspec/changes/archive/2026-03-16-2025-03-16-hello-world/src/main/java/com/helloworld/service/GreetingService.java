package com.helloworld.service;

import com.helloworld.model.GreetingResponse;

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
