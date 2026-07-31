package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Enrollment operations.
 * Contains business logic for managing student-course enrollments.
 */
public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enroll a student in a course.
     * Automatically generates enrollment ID and sets current date.
     */
    public Enrollment enrollStudent(int studentId, int courseId) {
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, LocalDate.now(), "ACTIVE");
        enrollments.add(enrollment);
        return enrollment;
    }

    /**
     * Overloaded method: Enroll a student with explicit enrollment date.
     * Demonstrates method overloading.
     */
    public Enrollment enrollStudent(int studentId, int courseId, LocalDate enrollmentDate) {
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, enrollmentDate, "ACTIVE");
        enrollments.add(enrollment);
        return enrollment;
    }

    /**
     * Retrieves an enrollment by ID.
     * Throws EntityNotFoundException if enrollment not found.
     */
    public Enrollment getEnrollmentById(int enrollmentId) throws EntityNotFoundException {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
    }

    /**
     * Gets all enrollments for a specific student.
     */
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        List<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }

    /**
     * Gets all enrollments for a specific course.
     */
    public List<Enrollment> getEnrollmentsByCourseId(int courseId) {
        List<Enrollment> courseEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                courseEnrollments.add(enrollment);
            }
        }
        return courseEnrollments;
    }

    /**
     * Returns all enrollments in the system.
     */
    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    /**
     * Returns all active enrollments.
     */
    public List<Enrollment> getAllActiveEnrollments() {
        List<Enrollment> activeEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if ("ACTIVE".equals(enrollment.getStatus())) {
                activeEnrollments.add(enrollment);
            }
        }
        return activeEnrollments;
    }

    /**
     * Updates the status of an enrollment.
     * Possible statuses: ACTIVE, COMPLETED, CANCELLED
     */
    public void updateEnrollmentStatus(int enrollmentId, String newStatus) throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(newStatus);
    }

    /**
     * Marks an enrollment as completed.
     */
    public void completeEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, "COMPLETED");
    }

    /**
     * Marks an enrollment as cancelled.
     */
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, "CANCELLED");
    }

    /**
     * Checks if a student is already enrolled in a course.
     */
    public boolean isStudentEnrolledInCourse(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && 
                enrollment.getCourseId() == courseId && 
                "ACTIVE".equals(enrollment.getStatus())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Deletes an enrollment from the system.
     */
    public void deleteEnrollment(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollments.remove(enrollment);
    }

    /**
     * Returns the total number of enrollments.
     */
    public int getTotalEnrollmentCount() {
        return enrollments.size();
    }

    /**
     * Returns the number of active enrollments.
     */
    public int getActiveEnrollmentCount() {
        return getAllActiveEnrollments().size();
    }
}
