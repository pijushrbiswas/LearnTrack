package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import java.util.ArrayList;
import java.util.List;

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
            if (course.getId() == courseId) {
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
        if (existing != null) {
            existing.setCourseName(course.getCourseName());
            existing.setDescription(course.getDescription());
            existing.setDurationInWeeks(course.getDurationInWeeks());
            existing.setStatus(course.getStatus());
        }
    }

    @Override
    public void delete(Course course) {
        courses.remove(course);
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
            if (course.getStatus() == CourseStatus.ACTIVE) {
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
            if (course.getStatus() == CourseStatus.INACTIVE) {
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
