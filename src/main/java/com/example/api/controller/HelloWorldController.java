package com.example.api.controller;

import com.example.api.constants.ApiConstants;
import com.example.api.dto.ErrorResponse;
import com.example.api.dto.MessageResponse;
import com.example.api.service.GreetingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for greeting operations.
 * Provides endpoints to generate personalized greetings based on name validation rules.
 */
@RestController
@RequestMapping
public class HelloWorldController {

    private static final Logger logger = LoggerFactory.getLogger(HelloWorldController.class);

    private final GreetingService greetingService;

    /**
     * Constructs a new HelloWorldController with the specified greeting service.
     *
     * @param greetingService the service to handle greeting logic
     */
    public HelloWorldController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    /**
     * Generates a personalized greeting for names starting with letters A-M (case-insensitive).
     *
     * @param name the name to greet, must start with a letter between A-M
     * @return 200 OK with greeting message if valid, 400 Bad Request with error otherwise
     */
    @GetMapping(path = "/hello-world")
    public ResponseEntity<?> hello(@RequestParam(value = "name", required = false) String name) {
        logger.debug(ApiConstants.LOG_GREETING_REQUEST, name);
        
        if (name == null || name.isBlank()) {
            logger.warn(ApiConstants.LOG_INVALID_NULL_OR_BLANK);
            return ResponseEntity.badRequest().body(new ErrorResponse(ApiConstants.INVALID_INPUT_MESSAGE));
        }
        
        String trimmedName = name.strip();
        
        if (greetingService.isFirstHalfValid(trimmedName)) {
            String display = greetingService.capitalize(trimmedName);
            logger.info(ApiConstants.LOG_SUCCESSFUL_GREETING, trimmedName);
            return ResponseEntity.ok(new MessageResponse(ApiConstants.GREETING_PREFIX + display));
        }
        
        logger.warn(ApiConstants.LOG_INVALID_NAME_RANGE, trimmedName);
        return ResponseEntity.badRequest().body(new ErrorResponse(ApiConstants.INVALID_INPUT_MESSAGE));
    }
}
