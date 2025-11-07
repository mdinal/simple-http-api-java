package com.example.api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreetingServiceTest {

    private GreetingService greetingService;

    @BeforeEach
    void setUp() {
        greetingService = new GreetingService();
    }

    @Test
        void isFirstHalfValidFirstLetterAReturnsTrue() {
        assertTrue(greetingService.isFirstHalfValid("Alice"));
    }

    @Test
        void isFirstHalfValidFirstLetterMReturnsTrue() {
        assertTrue(greetingService.isFirstHalfValid("Mary"));
    }

    @Test
        void isFirstHalfValidFirstLetterNReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("Nancy"));
    }

    @Test
        void isFirstHalfValidFirstLetterZReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("Zoe"));
    }

    @Test
        void isFirstHalfValidLowercaseFirstHalfReturnsTrue() {
        assertTrue(greetingService.isFirstHalfValid("alice"));
    }

    @Test
        void isFirstHalfValidLowercaseSecondHalfReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("nancy"));
    }

    @Test
        void isFirstHalfValidNullInputReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid(null));
    }

    @Test
        void isFirstHalfValidEmptyStringReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid(""));
    }

    @Test
        void isFirstHalfValidWhitespaceOnlyReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("   "));
    }

    @Test
        void isFirstHalfValidStartsWithNumberReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("1Alice"));
    }

    @Test
        void isFirstHalfValidStartsWithSpecialCharReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("@Alice"));
    }

    @Test
        void isFirstHalfValidWithLeadingWhitespaceReturnsTrue() {
        assertTrue(greetingService.isFirstHalfValid("  Alice"));
    }

    @Test
        void isFirstHalfValidNonAsciiFirstCharReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("Álvaro"));
    }

    @Test
        void isFirstHalfValidSpecialCharFirstCharReturnsFalse() {
        assertFalse(greetingService.isFirstHalfValid("#Alice"));
    }

    @Test
        void capitalizeNormalInputCapitalizesCorrectly() {
        assertEquals("Alice", greetingService.capitalize("alice"));
    }

    @Test
        void capitalizeAlreadyCapitalizedReturnsCapitalized() {
        assertEquals("Alice", greetingService.capitalize("Alice"));
    }

    @Test
        void capitalizeAllUppercaseCapitalizesCorrectly() {
        assertEquals("Alice", greetingService.capitalize("ALICE"));
    }

    @Test
        void capitalizeMixedCaseCapitalizesCorrectly() {
        assertEquals("Alice", greetingService.capitalize("aLiCe"));
    }

    @Test
        void capitalizeSingleCharCapitalizesCorrectly() {
        assertEquals("A", greetingService.capitalize("a"));
    }

    @Test
        void capitalizeNullInputReturnsEmptyString() {
        assertEquals("", greetingService.capitalize(null));
    }

    @Test
        void capitalizeEmptyStringReturnsEmptyString() {
        assertEquals("", greetingService.capitalize(""));
    }

    @Test
        void capitalizeWhitespaceOnlyReturnsEmptyString() {
        assertEquals("", greetingService.capitalize("   "));
    }

    @Test
        void capitalizeNonAsciiReturnsCapitalized() {
        assertEquals("Álvaro", greetingService.capitalize("álvaro"));
    }

    @Test
        void capitalizeWithNumbersAndSpecialCharsReturnsCorrect() {
        assertEquals("123alice", greetingService.capitalize("123ALICE"));
        assertEquals("@alice", greetingService.capitalize("@ALICE"));
    }
}
