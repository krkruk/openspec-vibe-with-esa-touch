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
