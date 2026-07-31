package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

/**
 * Service class for managing Course operations.
 * Contains business logic for CRUD operations on courses.
 * Uses CourseRepository for data access (Repository pattern).
 */
public class CourseService {
    private CourseRepository courseRepository = new CourseRepository();

    /**
     * Adds a new course to the system.
     * Automatically generates the next course ID.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks, CourseStatus.ACTIVE);
        courseRepository.save(course);
        return course;
    }

    /**
     * Overloaded method: Adds a course with minimal information.
     * Demonstrates method overloading.
     */
    public Course addCourse(String courseName, int durationInWeeks) {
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
                               String description, int durationInWeeks) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
        courseRepository.update(course);
        return course;
    }

    /**
     * Deactivates a course.
     */
    public void deactivateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setStatus(CourseStatus.INACTIVE);
        courseRepository.update(course);
    }

    /**
     * Activates a previously deactivated course.
     */
    public void activateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setStatus(CourseStatus.ACTIVE);
        courseRepository.update(course);
    }

    /**
     * Deletes a course from the system (permanent removal).
     * Use deactivateCourse if you want to preserve data.
     */
    public void deleteCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        courseRepository.delete(course);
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
