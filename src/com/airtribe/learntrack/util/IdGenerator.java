package com.airtribe.learntrack.util;

/**
 * Utility class for generating unique IDs using static members.
 * Demonstrates the use of static variables and static methods.
 * Static members are shared across all instances of the class.
 */
public class IdGenerator {
    // Static fields for ID counters - shared across all instances
    private static int studentIdCounter = 100;
    private static int courseIdCounter = 200;
    private static int enrollmentIdCounter = 300;

    // Private constructor to prevent instantiation
    // This is a common pattern for utility classes
    private IdGenerator() {
    }

    /**
     * Generates and returns the next unique Student ID.
     * Uses a static method that modifies static state.
     */
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    /**
     * Generates and returns the next unique Course ID.
     */
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    /**
     * Generates and returns the next unique Enrollment ID.
     */
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    /**
     * Resets all ID counters (useful for testing).
     */
    public static void resetAllCounters() {
        studentIdCounter = 100;
        courseIdCounter = 200;
        enrollmentIdCounter = 300;
    }

    /**
     * Returns the current student ID counter without incrementing.
     */
    public static int getCurrentStudentIdCounter() {
        return studentIdCounter;
    }

    /**
     * Returns the current course ID counter without incrementing.
     */
    public static int getCurrentCourseIdCounter() {
        return courseIdCounter;
    }

    /**
     * Returns the current enrollment ID counter without incrementing.
     */
    public static int getCurrentEnrollmentIdCounter() {
        return enrollmentIdCounter;
    }
}
