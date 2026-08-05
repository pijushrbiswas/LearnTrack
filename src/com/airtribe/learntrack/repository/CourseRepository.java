package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Repository for Course entity.
 * Handles all data access operations for courses.
 */
public class CourseRepository implements Repository<Course, Integer> {
    private List<Course> courses = new ArrayList<>();

    @Override
    public void save(Course course) {
        courses.add(course);
    }

    @Override
    public Course findById(Integer courseId) {
        for (Course course : courses) {
            if (courseId != null && Objects.equals(course.getId(), courseId)) {
                return course;
            }
        }
        return null;
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public void update(Course course) {
        Course existing = findById(course.getId());
        if (existing == null) {
            throw new IllegalArgumentException("Course with ID " + course.getId() + " not found.");
        }
        existing.setCourseName(course.getCourseName());
        existing.setDescription(course.getDescription());
        existing.setDurationInWeeks(course.getDurationInWeeks());
        existing.setActive(course.isActive());
    }

    @Override
    public boolean existsById(Integer courseId) {
        return findById(courseId) != null;
    }

    /**
     * Find all active courses
     */
    public List<Course> findAllActive() {
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    /**
     * Find all inactive courses
     */
    public List<Course> findAllInactive() {
        List<Course> inactiveCourses = new ArrayList<>();
        for (Course course : courses) {
            if (!course.isActive()) {
                inactiveCourses.add(course);
            }
        }
        return inactiveCourses;
    }

    /**
     * Count total courses
     */
    public int count() {
        return courses.size();
    }

    /**
     * Count active courses
     */
    public int countActive() {
        return findAllActive().size();
    }
}
