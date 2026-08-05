package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class for managing Enrollment operations.
 * Contains business logic for managing student-course enrollments.
 */
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService() {
        this(new EnrollmentRepository(), new StudentService(), new CourseService());
    }

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enroll a student in a course.
     * Automatically generates enrollment ID and sets current date.
     */
    public Enrollment enrollStudent(int studentId, int courseId) throws EntityNotFoundException, InvalidInputException {
        return enrollStudent(studentId, courseId, LocalDate.now());
    }

    /**
     * Overloaded method: Enroll a student with explicit enrollment date.
     */
    public Enrollment enrollStudent(int studentId, int courseId, LocalDate enrollmentDate)
            throws EntityNotFoundException, InvalidInputException {
        validateEnrollmentEligibility(studentId, courseId);
        if (enrollmentDate == null) {
            throw new InvalidInputException("Enrollment date cannot be null.");
        }

        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, enrollmentDate, EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    private void validateEnrollmentEligibility(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.getStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Student with ID " + studentId + " is inactive and cannot be enrolled.");
        }

        Course course = courseService.getCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Course with ID " + courseId + " is inactive and cannot accept enrollments.");
        }

        if (enrollmentRepository.hasActiveEnrollment(studentId, courseId)) {
            throw new InvalidInputException("Student is already enrolled in this course.");
        }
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
    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus)
            throws EntityNotFoundException, InvalidInputException {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        if (newStatus == null) {
            throw new InvalidInputException("Enrollment status cannot be null.");
        }
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE && enrollment.getStatus() != newStatus) {
            throw new InvalidInputException(
                    "Only active enrollments can change status. Current status: " + enrollment.getStatus().getDisplayName());
        }
        enrollment.setStatus(newStatus);
        enrollmentRepository.update(enrollment);
    }

    /**
     * Marks an enrollment as completed.
     */
    public void completeEnrollment(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    /**
     * Marks an enrollment as cancelled.
     */
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        updateEnrollmentStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    /**
     * Checks if a student is already enrolled in a course.
     */
    public boolean hasActiveEnrollmentInCourse(int studentId, int courseId) {
        return enrollmentRepository.hasActiveEnrollment(studentId, courseId);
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
