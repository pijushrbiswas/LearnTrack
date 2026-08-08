package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Student operations.
 * Contains business logic for CRUD operations on students.
 */
public class StudentService {
    private final List<Student> students;

    public StudentService() {
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new student to the system.
     * Automatically generates the next student ID.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) throws InvalidInputException {
        validateStudentDetails(firstName, lastName, email, batch);
        Student student = new Student(firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    /**
     * Overloaded method: Adds a student without email.
     */
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        validateStudentDetails(firstName, lastName, batch);
        Student student = new Student(firstName, lastName, batch);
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
                                 String email, String batch) throws EntityNotFoundException, InvalidInputException {
        validateStudentDetails(firstName, lastName, email, batch);
        Student student = getStudentById(studentId);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
        return student;
    }

    private void validateStudentDetails(String firstName, String lastName, String batch) throws InvalidInputException {
        if (!InputValidator.isValidString(firstName)
                || !InputValidator.isValidString(lastName)
                || !InputValidator.isValidString(batch)) {
            throw new InvalidInputException("First name, last name, and batch cannot be empty.");
        }
    }

    private void validateStudentDetails(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        validateStudentDetails(firstName, lastName, batch);
        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Email must be a valid non-empty email address.");
        }
    }

    /**
     * Deactivates a student (sets active to false).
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
