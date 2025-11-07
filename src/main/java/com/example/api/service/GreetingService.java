package com.example.api.service;

import com.example.api.constants.ApiConstants;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service for greeting-related business logic.
 * Handles name validation and formatting for personalized greetings.
 *
 * @implNote This service enforces the following validation rules:
 * <ul>
 *   <li>Name must not be null or blank</li>
 *   <li>First character must be a letter</li>
 *   <li>First letter must be in the range A-M (case-insensitive)</li>
 * </ul>
 */
@Service
public class GreetingService {

    private static final Logger logger = LoggerFactory.getLogger(GreetingService.class);

    /**
     * Validates if a name starts with a letter in the first half of the alphabet (A-M).
     * The check is case-insensitive.
     *
     * @param name the name to validate (will be trimmed)
     * @return true if the name starts with A-M (case-insensitive), false otherwise
     * @throws NullPointerException if name is null
     */
    public boolean isFirstHalfValid(String name) {
        logger.debug(ApiConstants.LOG_VALIDATING_NAME, name);
        
        if (StringUtils.isBlank(name)) {
            logger.debug(ApiConstants.LOG_VALIDATION_RESULT, name, false);
            return false;
        }
        
        String trimmed = name.trim();
        char first = trimmed.charAt(0);
        
        boolean isValid = Character.isLetter(first) && 
                         Character.toUpperCase(first) >= 'A' && 
                         Character.toUpperCase(first) <= 'M';
                         
        logger.debug(ApiConstants.LOG_VALIDATION_RESULT, trimmed, isValid);
        return isValid;
    }

    /**
     * Capitalizes a string by making the first character uppercase and the rest lowercase.
     * Uses proper title case formatting.
     *
     * @param s the string to capitalize (will be trimmed and converted)
     * @return the capitalized string, or empty string if input is null or blank
     */
    public String capitalize(String s) {
        logger.debug(ApiConstants.LOG_CAPITALIZING, s);
        
        if (StringUtils.isBlank(s)) {
            logger.debug(ApiConstants.LOG_BLANK_INPUT);
            return "";
        }
        
        String result = StringUtils.capitalize(s.trim().toLowerCase());
        logger.debug(ApiConstants.LOG_CAPITALIZATION_RESULT, result);
        return result;
    }
}

