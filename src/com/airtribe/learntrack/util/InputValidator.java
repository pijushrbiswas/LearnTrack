package com.airtribe.learntrack.util;

/**
 * Utility class for input validation.
 * Demonstrates static methods for common validation tasks.
 */
public class InputValidator {
    
    private InputValidator() {
    }

    /**
     * Validates that a string is not null or empty.
     */
    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Validates that a string is a valid email address (basic validation).
     */
    public static boolean isValidEmail(String email) {
        return isValidString(email) && email.contains("@") && email.contains(".");
    }

    /**
     * Validates that an integer is positive.
     */
    public static boolean isPositive(int number) {
        return number > 0;
    }

    /**
     * Validates that an integer is non-negative.
     */
    public static boolean isNonNegative(int number) {
        return number >= 0;
    }

    /**
     * Safely parses a string to integer.
     * Returns null if parsing fails.
     */
    public static Integer parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
