package com.airtribe.learntrack.util;

/**
 * Utility class for input validation.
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
     * Validates that a string has a basic email structure.
     */
    public static boolean isValidEmail(String email) {
        if (!isValidString(email)) {
            return false;
        }

        String trimmedEmail = email.trim();
        int atIndex = trimmedEmail.indexOf('@');

        if (atIndex <= 0 || atIndex != trimmedEmail.lastIndexOf('@')) {
            return false;
        }

        String localPart = trimmedEmail.substring(0, atIndex);
        String domainPart = trimmedEmail.substring(atIndex + 1);

        if (localPart.isEmpty() || domainPart.isEmpty() || domainPart.startsWith(".") || domainPart.endsWith(".")) {
            return false;
        }

        int dotIndex = domainPart.indexOf('.');
        if (dotIndex <= 0 || dotIndex == domainPart.length() - 1) {
            return false;
        }

        return !trimmedEmail.contains("..") && !trimmedEmail.contains(" ");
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
        if (input == null) {
            return null;
        }

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
