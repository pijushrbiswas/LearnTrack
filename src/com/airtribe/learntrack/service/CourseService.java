package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

/**
 * Service class for managing Course operations.
 * Contains business logic for CRUD operations on courses.
 */
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService() {
        this(new CourseRepository());
    }

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * Adds a new course to the system.
     * Automatically generates the next course ID.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException {
        validateCourseDetails(courseName, description, durationInWeeks);
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks, true);
        courseRepository.save(course);
        return course;
    }

    /**
     * Overloaded method: Adds a course with minimal information.
     */
    public Course addCourse(String courseName, int durationInWeeks) throws InvalidInputException {
        validateCourseNameAndDuration(courseName, durationInWeeks);
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, durationInWeeks);
        courseRepository.save(course);
        return course;
    }

    /**
     * Retrieves a course by ID.
     * Throws EntityNotFoundException if course not found.
     */
    public Course getCourseById(int courseId) throws EntityNotFoundException {
        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found.");
        }
        return course;
    }

    /**
     * Returns all courses in the system.
     */
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Returns all active courses.
     */
    public List<Course> getAllActiveCourses() {
        return courseRepository.findAllActive();
    }

    /**
     * Updates an existing course's information.
     */
    public Course updateCourse(int courseId, String courseName, 
                               String description, int durationInWeeks)
            throws EntityNotFoundException, InvalidInputException {
        validateCourseDetails(courseName, description, durationInWeeks);
        Course course = getCourseById(courseId);
        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
        courseRepository.update(course);
        return course;
    }

    private void validateCourseDetails(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        validateCourseNameAndDuration(courseName, durationInWeeks);
        if (!InputValidator.isValidString(description)) {
            throw new InvalidInputException("Course description cannot be empty.");
        }
    }

    private void validateCourseNameAndDuration(String courseName, int durationInWeeks) throws InvalidInputException {
        if (!InputValidator.isValidString(courseName)) {
            throw new InvalidInputException("Course name cannot be empty.");
        }

        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be a positive number.");
        }
    }

    /**
     * Deactivates a course.
     */
    public void deactivateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setActive(false);
        courseRepository.update(course);
    }

    /**
     * Activates a previously deactivated course.
     */
    public void activateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setActive(true);
        courseRepository.update(course);
    }

    /**
     * Returns the total number of courses.
     */
    public int getTotalCourseCount() {
        return courseRepository.count();
    }

    /**
     * Returns the number of active courses.
     */
    public int getActiveCourseCount() {
        return courseRepository.countActive();
    }
}
