package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Student operations.
 * Contains business logic for CRUD operations on students.
 * Demonstrates separation of concerns: service layer handles logic,
 * UI layer handles presentation.
 */
public class StudentService {
    private List<Student> students = new ArrayList<>();

    /**
     * Adds a new student to the system.
     * Automatically generates the next student ID.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId, firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    /**
     * Overloaded method: Adds a student without email.
     * Demonstrates method overloading.
     */
    public Student addStudent(String firstName, String lastName, String batch) {
        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId, firstName, lastName, batch);
        students.add(student);
        return student;
    }

    /**
     * Retrieves a student by ID.
     * Throws EntityNotFoundException if student not found.
     */
    public Student getStudentById(int studentId) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + studentId + " not found.");
    }

    /**
     * Returns all students in the system.
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Returns all active students.
     */
    public List<Student> getAllActiveStudents() {
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /**
     * Updates an existing student's information.
     */
    public Student updateStudent(int studentId, String firstName, String lastName, 
                                 String email, String batch) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
        return student;
    }

    /**
     * Deactivates a student (sets active to false).
     * This is preferred over deletion to maintain data integrity.
     */
    public void deactivateStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        student.setActive(false);
    }

    /**
     * Activates a previously deactivated student.
     */
    public void activateStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        student.setActive(true);
    }

    /**
     * Deletes a student from the system (permanent removal).
     * Use deactivateStudent if you want to preserve data.
     */
    public void deleteStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        students.remove(student);
    }

    /**
     * Returns the total number of students.
     */
    public int getTotalStudentCount() {
        return students.size();
    }

    /**
     * Returns the number of active students.
     */
    public int getActiveStudentCount() {
        return getAllActiveStudents().size();
    }
}
