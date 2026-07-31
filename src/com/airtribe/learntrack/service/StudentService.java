package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

/**
 * Service class for managing Student operations.
 * Contains business logic for CRUD operations on students.
 * Demonstrates the Service layer pattern using Repository for data access.
 */
public class StudentService {
    private StudentRepository studentRepository = new StudentRepository();

    /**
     * Adds a new student to the system.
     * Automatically generates the next student ID.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId, firstName, lastName, email, batch);
        studentRepository.save(student);
        return student;
    }

    /**
     * Overloaded method: Adds a student without email.
     * Demonstrates method overloading.
     */
    public Student addStudent(String firstName, String lastName, String batch) {
        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId, firstName, lastName, batch);
        studentRepository.save(student);
        return student;
    }

    /**
     * Retrieves a student by ID.
     * Throws EntityNotFoundException if student not found.
     */
    public Student getStudentById(int studentId) throws EntityNotFoundException {
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found.");
        }
        return student;
    }

    /**
     * Returns all students in the system.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Returns all active students.
     */
    public List<Student> getAllActiveStudents() {
        return studentRepository.findAllActive();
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
        studentRepository.update(student);
        return student;
    }

    /**
     * Deactivates a student (sets active to false).
     * This is preferred over deletion to maintain data integrity.
     */
    public void deactivateStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        student.setActive(false);
        studentRepository.update(student);
    }

    /**
     * Activates a previously deactivated student.
     */
    public void activateStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        student.setActive(true);
        studentRepository.update(student);
    }

    /**
     * Deletes a student from the system (permanent removal).
     * Use deactivateStudent if you want to preserve data.
     */
    public void deleteStudent(int studentId) throws EntityNotFoundException {
        Student student = getStudentById(studentId);
        studentRepository.delete(student);
    }

    /**
     * Returns the total number of students.
     */
    public int getTotalStudentCount() {
        return studentRepository.count();
    }

    /**
     * Returns the number of active students.
     */
    public int getActiveStudentCount() {
        return studentRepository.countActive();
    }
}
