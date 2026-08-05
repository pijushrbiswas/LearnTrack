package com.airtribe.learntrack.util;

/**
 * Utility class for generating unique IDs using static members.
 */
public class IdGenerator {
    // Static fields for ID counters - shared across all instances
    private static int studentIdCounter = 100;
    private static int courseIdCounter = 200;
    private static int enrollmentIdCounter = 300;

    private IdGenerator() {
    }

    /**
     * Generates and returns the next unique Student ID.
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

}
