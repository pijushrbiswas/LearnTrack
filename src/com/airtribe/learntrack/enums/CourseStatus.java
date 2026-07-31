package com.airtribe.learntrack.enums;

/**
 * Enum representing the possible statuses of a course.
 * Demonstrates use of enums for fixed values instead of booleans.
 */
public enum CourseStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive");

    private final String displayName;

    CourseStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Get enum from string value (case-insensitive)
     */
    public static CourseStatus fromString(String value) {
        if (value == null) {
            return ACTIVE;
        }
        for (CourseStatus status : CourseStatus.values()) {
            if (status.name().equalsIgnoreCase(value) || status.displayName.equalsIgnoreCase(value)) {
                return status;
            }
        }
        return ACTIVE;
    }
}
