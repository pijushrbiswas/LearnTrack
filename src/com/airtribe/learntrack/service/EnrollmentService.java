package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class for managing Enrollment operations.
 * Contains business logic for managing student-course enrollments.
 * Uses EnrollmentRepository for data access (Repository pattern).
 */
public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

    /**
     * Enroll a student in a course.
     * Automatically generates enrollment ID and sets current date.
     */
    public Enrollment enrollStudent(int studentId, int courseId) {
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    /**
     * Overloaded method: Enroll a student with explicit enrollment date.
     * Demonstrates method overloading.
     */
    public Enrollment enrollStudent(int studentId, int courseId, LocalDate enrollmentDate) {
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, enrollmentDate, EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    /**
     * Retrieves an enrollment by ID.
     * Throws EntityNotFoundException if enrollment not found.
     */
    public Enrollment getEnrollmentById(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
        }
        return enrollment;
    }

    /**
     * Gets all enrollments for a specific student.
     */
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    /**
     * Gets all enrollments for a specific course.
     */
    public List<Enrollment> getEnrollmentsByCourseId(int courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    /**
     * Returns all enrollments in the system.
     */
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    /**
     * Returns all active enrollments.
     */
    public List<Enrollment> getAllActiveEnrollments() {
        return enrollmentRepository.findAllActive();
    }

    /**
     * Updates the status of an enrollment.
     * Possible statuses: ACTIVE, COMPLETED, CANCELLED
     */
    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(newStatus);
        enrollmentRepository.update(enrollment);
    }

    /**
     * Marks an enrollment as completed.
     */
    public void completeEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    /**
     * Marks an enrollment as cancelled.
     */
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    /**
     * Checks if a student is already enrolled in a course.
     */
    public boolean isStudentEnrolledInCourse(int studentId, int courseId) {
        return enrollmentRepository.isEnrolled(studentId, courseId);
    }

    /**
     * Deletes an enrollment from the system.
     */
    public void deleteEnrollment(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollmentRepository.delete(enrollment);
    }

    /**
     * Returns the total number of enrollments.
     */
    public int getTotalEnrollmentCount() {
        return enrollmentRepository.count();
    }

    /**
     * Returns the number of active enrollments.
     */
    public int getActiveEnrollmentCount() {
        return enrollmentRepository.countActive();
    }
}
