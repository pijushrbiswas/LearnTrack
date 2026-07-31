package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository for Student entity.
 * Handles all data access operations for students.
 * Demonstrates the Repository pattern - separating data access from business logic.
 */
public class StudentRepository implements Repository<Student, Integer> {
    private List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public Student findById(Integer studentId) {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        return null;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public void update(Student student) {
        Student existing = findById(student.getId());
        if (existing != null) {
            existing.setFirstName(student.getFirstName());
            existing.setLastName(student.getLastName());
            existing.setEmail(student.getEmail());
            existing.setBatch(student.getBatch());
            existing.setActive(student.isActive());
        }
    }

    @Override
    public void delete(Student student) {
        students.remove(student);
    }

    @Override
    public boolean existsById(Integer studentId) {
        return findById(studentId) != null;
    }

    /**
     * Find all active students
     */
    public List<Student> findAllActive() {
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /**
     * Find all inactive students
     */
    public List<Student> findAllInactive() {
        List<Student> inactiveStudents = new ArrayList<>();
        for (Student student : students) {
            if (!student.isActive()) {
                inactiveStudents.add(student);
            }
        }
        return inactiveStudents;
    }

    /**
     * Count total students
     */
    public int count() {
        return students.size();
    }

    /**
     * Count active students
     */
    public int countActive() {
        return findAllActive().size();
    }
}
