package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Repository for Enrollment entity.
 * Handles all data access operations for enrollments.
 */
public class EnrollmentRepository implements Repository<Enrollment, Integer> {
    private List<Enrollment> enrollments = new ArrayList<>();

    @Override
    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    @Override
    public Enrollment findById(Integer enrollmentId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollmentId != null && Objects.equals(enrollment.getId(), enrollmentId)) {
                return enrollment;
            }
        }
        return null;
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public void update(Enrollment enrollment) {
        Enrollment existing = findById(enrollment.getId());
        if (existing == null) {
            throw new IllegalArgumentException("Enrollment with ID " + enrollment.getId() + " not found.");
        }
        existing.setStudentId(enrollment.getStudentId());
        existing.setCourseId(enrollment.getCourseId());
        existing.setEnrollmentDate(enrollment.getEnrollmentDate());
        existing.setStatus(enrollment.getStatus());
    }

    @Override
    public boolean existsById(Integer enrollmentId) {
        return findById(enrollmentId) != null;
    }

    /**
     * Find all active enrollments
     */
    public List<Enrollment> findAllActive() {
        List<Enrollment> activeEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                activeEnrollments.add(enrollment);
            }
        }
        return activeEnrollments;
    }

    /**
     * Find all enrollments for a specific student
     */
    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }

    /**
     * Find all enrollments for a specific course
     */
    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> courseEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                courseEnrollments.add(enrollment);
            }
        }
        return courseEnrollments;
    }

    /**
     * Check if a student is already enrolled in a course
     */
    public boolean hasActiveEnrollment(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && 
                enrollment.getCourseId() == courseId && 
                enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    /**
     * Count total enrollments
     */
    public int count() {
        return enrollments.size();
    }

    /**
     * Count active enrollments
     */
    public int countActive() {
        return findAllActive().size();
    }
}
