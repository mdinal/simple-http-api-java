package com.example.api.constants;

/**
 * Application-wide constants for the greeting API.
 */
public final class ApiConstants {

    /**
     * Error message returned when input validation fails.
     */
    public static final String INVALID_INPUT_MESSAGE = "Invalid Input";

    /**
     * Prefix used in successful greeting messages.
     */
    public static final String GREETING_PREFIX = "Hello ";

    // Log message constants
    /**
     * Log message for received greeting requests.
     */
    public static final String LOG_GREETING_REQUEST = "Received greeting request for name: {}";

    /**
     * Log message for null or blank name validation failure.
     */
    public static final String LOG_INVALID_NULL_OR_BLANK = "Invalid request: name is null or blank";

    /**
     * Log message for successful greeting generation.
     */
    public static final String LOG_SUCCESSFUL_GREETING = "Successfully generated greeting for: {}";

    /**
     * Log message for name not starting with A-M validation failure.
     */
    public static final String LOG_INVALID_NAME_RANGE = "Invalid request: name '{}' does not start with A-M";

    /**
     * Log message for validation check on name.
     */
    public static final String LOG_VALIDATING_NAME = "Validating name: {}";

    /**
     * Log message for name validation result.
     */
    public static final String LOG_VALIDATION_RESULT = "Name validation result for '{}': {}";

    /**
     * Log message for blank input in capitalize method.
     */
    public static final String LOG_BLANK_INPUT = "Received blank input for capitalization";

    /**
     * Log message for capitalizing input.
     */
    public static final String LOG_CAPITALIZING = "Capitalizing input: {}";

    /**
     * Log message for capitalization result.
     */
    public static final String LOG_CAPITALIZATION_RESULT = "Capitalization result: '{}'";

    /**
     * Private constructor to prevent instantiation.
     */
    private ApiConstants() {
        throw new AssertionError("Constants class should not be instantiated");
    }
}
