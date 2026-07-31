package com.airtribe.learntrack.enums;

/**
 * Enum representing the possible statuses of an enrollment.
 * Demonstrates use of enums for fixed values instead of strings.
 */
public enum EnrollmentStatus {
    ACTIVE("Active"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");

    private final String displayName;

    EnrollmentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Get enum from string value (case-insensitive)
     */
    public static EnrollmentStatus fromString(String value) {
        if (value == null) {
            return ACTIVE;
        }
        for (EnrollmentStatus status : EnrollmentStatus.values()) {
            if (status.name().equalsIgnoreCase(value) || status.displayName.equalsIgnoreCase(value)) {
                return status;
            }
        }
        return ACTIVE;
    }
}
