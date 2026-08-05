package com.airtribe.learntrack.entity;

/**
 * Base class representing a Person in the system.
 */
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    // Parameterized constructor
    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and Setters (Encapsulation)
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a display name combining first and last name.
     * This method demonstrates polymorphism - it can be overridden in child classes.
     */
    public String getDisplayName() {
        String safeFirstName = firstName == null ? "" : firstName.trim();
        String safeLastName = lastName == null ? "" : lastName.trim();

        if (safeFirstName.isEmpty() && safeLastName.isEmpty()) {
            return "Unknown";
        }
        if (safeFirstName.isEmpty()) {
            return safeLastName;
        }
        if (safeLastName.isEmpty()) {
            return safeFirstName;
        }
        return safeFirstName + " " + safeLastName;
    }

    protected String getMaskedEmail() {
        if (email == null || email.trim().isEmpty()) {
            return "(not set)";
        }

        int atIndex = email.indexOf('@');
        if (atIndex <= 0) {
            return "***";
        }

        return email.charAt(0) + "***" + email.substring(atIndex);
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + getMaskedEmail() + '\'' +
                '}';
    }
}
