package com.airtribe.learntrack.constants;

/**
 * Application-wide constants for the LearnTrack system.
 * Centralizes configuration values used throughout the application.
 */
public class AppConstants {
    // Prevent instantiation
    private AppConstants() {
    }

    // Application Info
    public static final String APP_NAME = "LearnTrack";
    public static final String APP_VERSION = "1.0.0";

    // ID Generator Starting Values
    public static final int STUDENT_ID_START = 100;
    public static final int COURSE_ID_START = 200;
    public static final int ENROLLMENT_ID_START = 300;

    // Input Validation
    public static final int MIN_DURATION_WEEKS = 1;
    public static final int MAX_DURATION_WEEKS = 52;
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;

    // Error Messages
    public static final String ERROR_STUDENT_NOT_FOUND = "Student with ID %d not found.";
    public static final String ERROR_COURSE_NOT_FOUND = "Course with ID %d not found.";
    public static final String ERROR_ENROLLMENT_NOT_FOUND = "Enrollment with ID %d not found.";
    public static final String ERROR_INVALID_INPUT = "Invalid input. Please try again.";
    public static final String ERROR_DUPLICATE_ENROLLMENT = "Student is already enrolled in this course.";
    public static final String ERROR_EMPTY_FIELD = "%s cannot be empty.";
    public static final String ERROR_INVALID_DURATION = "Duration must be between %d and %d weeks.";

    // Success Messages
    public static final String SUCCESS_STUDENT_ADDED = "Student added successfully! Student ID: %d";
    public static final String SUCCESS_COURSE_ADDED = "Course added successfully! Course ID: %d";
    public static final String SUCCESS_ENROLLMENT_ADDED = "Student enrolled successfully! Enrollment ID: %d";
    public static final String SUCCESS_UPDATED = "%s updated successfully!";
    public static final String SUCCESS_DELETED = "%s deleted successfully!";
    public static final String SUCCESS_ACTIVATED = "%s activated successfully!";
    public static final String SUCCESS_DEACTIVATED = "%s deactivated successfully!";
}
