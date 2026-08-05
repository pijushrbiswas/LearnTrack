package com.airtribe.learntrack.enums;

/**
 * Enum representing the possible statuses of an enrollment.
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
            throw new IllegalArgumentException("Enrollment status cannot be null.");
        }

        String normalizedValue = value.trim();
        for (EnrollmentStatus status : EnrollmentStatus.values()) {
            if (status.name().equalsIgnoreCase(normalizedValue)
                    || status.displayName.equalsIgnoreCase(normalizedValue)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid enrollment status: " + value);
    }
}
