package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

/**
 * Student class extending Person.
 */
public class Student extends Person {
    private String batch;
    private boolean active;

    // Constructor overloading: Constructor with basic info (no email)
    public Student(String firstName, String lastName, String batch) {
        this(firstName, lastName, null, batch);
    }

    // Constructor overloading: Constructor with all fields including email
    public Student(String firstName, String lastName, String email, String batch) {
        this(firstName, lastName, email, batch, true);
    }

    // Full parameterized constructor
    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        super(IdGenerator.getNextStudentId(), firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    // Getters and Setters
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Overrides the getDisplayName method from Person.
     * Demonstrates method overriding (polymorphism).
     */
    @Override
    public String getDisplayName() {
        String displayName = super.getDisplayName();
        if (batch == null || batch.trim().isEmpty()) {
            return displayName;
        }
        return displayName + " [Batch: " + batch + "]";
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", email='" + getMaskedEmail() + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }
}
