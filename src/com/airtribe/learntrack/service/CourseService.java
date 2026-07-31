package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Course operations.
 * Contains business logic for CRUD operations on courses.
 */
public class CourseService {
    private List<Course> courses = new ArrayList<>();

    /**
     * Adds a new course to the system.
     * Automatically generates the next course ID.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks, true);
        courses.add(course);
        return course;
    }

    /**
     * Overloaded method: Adds a course with minimal information.
     * Demonstrates method overloading.
     */
    public Course addCourse(String courseName, int durationInWeeks) {
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, durationInWeeks);
        courses.add(course);
        return course;
    }

    /**
     * Retrieves a course by ID.
     * Throws EntityNotFoundException if course not found.
     */
    public Course getCourseById(int courseId) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " not found.");
    }

    /**
     * Returns all courses in the system.
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Returns all active courses.
     */
    public List<Course> getAllActiveCourses() {
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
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
        return course;
    }

    /**
     * Deactivates a course.
     */
    public void deactivateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setActive(false);
    }

    /**
     * Activates a previously deactivated course.
     */
    public void activateCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        course.setActive(true);
    }

    /**
     * Deletes a course from the system (permanent removal).
     * Use deactivateCourse if you want to preserve data.
     */
    public void deleteCourse(int courseId) throws EntityNotFoundException {
        Course course = getCourseById(courseId);
        courses.remove(course);
    }

    /**
     * Returns the total number of courses.
     */
    public int getTotalCourseCount() {
        return courses.size();
    }

    /**
     * Returns the number of active courses.
     */
    public int getActiveCourseCount() {
        return getAllActiveCourses().size();
    }
}
