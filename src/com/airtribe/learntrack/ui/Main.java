package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Main class with menu-driven console UI for LearnTrack application.
 * Demonstrates:
 * - Menu-based user interaction
 * - Try-catch exception handling
 * - Separation of concerns (UI vs business logic)
 * - Control flow with loops and conditionals
 */
public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===================================");
        System.out.println("   Welcome to LearnTrack System    ");
        System.out.println("===================================");

        boolean running = true;
        while (running) {
            displayMainMenu();
            try {
                String choice = scanner.nextLine().trim();
                running = handleMainMenuChoice(choice);
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }

        System.out.println("\nThank you for using LearnTrack. Goodbye!");
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static boolean handleMainMenuChoice(String choice) {
        switch (choice) {
            case "1":
                studentManagementMenu();
                return true;
            case "2":
                courseManagementMenu();
                return true;
            case "3":
                enrollmentManagementMenu();
                return true;
            case "4":
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
                return true;
        }
    }

    // ==================== Student Management ====================
    private static void studentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Activate Student");
            System.out.println("7. Delete Student");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addStudent();
                        break;
                    case "2":
                        viewAllStudents();
                        break;
                    case "3":
                        searchStudentById();
                        break;
                    case "4":
                        updateStudent();
                        break;
                    case "5":
                        deactivateStudent();
                        break;
                    case "6":
                        activateStudent();
                        break;
                    case "7":
                        deleteStudent();
                        break;
                    case "8":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter batch: ");
        String batch = scanner.nextLine().trim();

        if (!InputValidator.isValidString(firstName) || !InputValidator.isValidString(lastName) ||
            !InputValidator.isValidString(batch)) {
            System.out.println("Error: First name, last name, and batch cannot be empty.");
            return;
        }

        Student student = studentService.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added successfully!");
        System.out.println("Student ID: " + student.getId());
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- All Students ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("Total: " + students.size() + " students");
    }

    private static void searchStudentById() throws EntityNotFoundException {
        System.out.print("Enter student ID: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            Student student = studentService.getStudentById(studentId);
            System.out.println("\n--- Student Details ---");
            System.out.println(student);
            System.out.println("Display Name: " + student.getDisplayName());
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            studentService.getStudentById(studentId);
            System.out.print("Enter new first name: ");
            String firstName = scanner.nextLine().trim();
            System.out.print("Enter new last name: ");
            String lastName = scanner.nextLine().trim();
            System.out.print("Enter new email: ");
            String email = scanner.nextLine().trim();
            System.out.print("Enter new batch: ");
            String batch = scanner.nextLine().trim();

            studentService.updateStudent(studentId, firstName, lastName, email, batch);
            System.out.println("Student updated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        System.out.print("Enter student ID to deactivate: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            studentService.deactivateStudent(studentId);
            System.out.println("Student deactivated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void activateStudent() {
        System.out.print("Enter student ID to activate: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            studentService.activateStudent(studentId);
            System.out.println("Student activated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            studentService.deleteStudent(studentId);
            System.out.println("Student deleted successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== Course Management ====================
    private static void courseManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Activate Course");
            System.out.println("7. Delete Course");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addCourse();
                        break;
                    case "2":
                        viewAllCourses();
                        break;
                    case "3":
                        searchCourseById();
                        break;
                    case "4":
                        updateCourse();
                        break;
                    case "5":
                        deactivateCourse();
                        break;
                    case "6":
                        activateCourse();
                        break;
                    case "7":
                        deleteCourse();
                        break;
                    case "8":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourse() {
        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine().trim();
        System.out.print("Enter course description: ");
        String description = scanner.nextLine().trim();
        System.out.print("Enter duration (weeks): ");
        String durationInput = scanner.nextLine().trim();

        if (!InputValidator.isValidString(courseName) || !InputValidator.isValidString(description)) {
            System.out.println("Error: Course name and description cannot be empty.");
            return;
        }

        Integer duration = InputValidator.parseInteger(durationInput);
        if (duration == null || duration <= 0) {
            System.out.println("Error: Duration must be a positive number.");
            return;
        }

        Course course = courseService.addCourse(courseName, description, duration);
        System.out.println("Course added successfully!");
        System.out.println("Course ID: " + course.getId());
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n--- All Courses ---");
        for (Course course : courses) {
            System.out.println(course);
        }
        System.out.println("Total: " + courses.size() + " courses");
    }

    private static void searchCourseById() {
        System.out.print("Enter course ID: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            Course course = courseService.getCourseById(courseId);
            System.out.println("\n--- Course Details ---");
            System.out.println(course);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCourse() {
        System.out.print("Enter course ID to update: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            courseService.getCourseById(courseId);
            System.out.print("Enter new course name: ");
            String courseName = scanner.nextLine().trim();
            System.out.print("Enter new description: ");
            String description = scanner.nextLine().trim();
            System.out.print("Enter new duration (weeks): ");
            String durationInput = scanner.nextLine().trim();

            Integer duration = InputValidator.parseInteger(durationInput);
            if (duration == null || duration <= 0) {
                System.out.println("Error: Duration must be a positive number.");
                return;
            }

            courseService.updateCourse(courseId, courseName, description, duration);
            System.out.println("Course updated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        System.out.print("Enter course ID to deactivate: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            courseService.deactivateCourse(courseId);
            System.out.println("Course deactivated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void activateCourse() {
        System.out.print("Enter course ID to activate: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            courseService.activateCourse(courseId);
            System.out.println("Course activated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteCourse() {
        System.out.print("Enter course ID to delete: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            courseService.deleteCourse(courseId);
            System.out.println("Course deleted successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== Enrollment Management ====================
    private static void enrollmentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Student Enrollments");
            System.out.println("4. View Course Enrollments");
            System.out.println("5. Complete Enrollment");
            System.out.println("6. Cancel Enrollment");
            System.out.println("7. Delete Enrollment");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        enrollStudent();
                        break;
                    case "2":
                        viewAllEnrollments();
                        break;
                    case "3":
                        viewStudentEnrollments();
                        break;
                    case "4":
                        viewCourseEnrollments();
                        break;
                    case "5":
                        completeEnrollment();
                        break;
                    case "6":
                        cancelEnrollment();
                        break;
                    case "7":
                        deleteEnrollment();
                        break;
                    case "8":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent() {
        System.out.print("Enter student ID: ");
        String studentInput = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(studentInput);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        System.out.print("Enter course ID: ");
        String courseInput = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(courseInput);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            studentService.getStudentById(studentId);
            courseService.getCourseById(courseId);

            if (enrollmentService.isStudentEnrolledInCourse(studentId, courseId)) {
                System.out.println("Error: Student is already enrolled in this course.");
                return;
            }

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.println("\n--- All Enrollments ---");
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
        System.out.println("Total: " + enrollments.size() + " enrollments");
    }

    private static void viewStudentEnrollments() {
        System.out.print("Enter student ID: ");
        String input = scanner.nextLine().trim();
        Integer studentId = InputValidator.parseInteger(input);

        if (studentId == null) {
            System.out.println("Error: Invalid student ID format.");
            return;
        }

        try {
            studentService.getStudentById(studentId);
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudentId(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }

            System.out.println("\n--- Enrollments for Student ID " + studentId + " ---");
            for (Enrollment enrollment : enrollments) {
                System.out.println(enrollment);
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewCourseEnrollments() {
        System.out.print("Enter course ID: ");
        String input = scanner.nextLine().trim();
        Integer courseId = InputValidator.parseInteger(input);

        if (courseId == null) {
            System.out.println("Error: Invalid course ID format.");
            return;
        }

        try {
            courseService.getCourseById(courseId);
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourseId(courseId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this course.");
                return;
            }

            System.out.println("\n--- Enrollments for Course ID " + courseId + " ---");
            for (Enrollment enrollment : enrollments) {
                System.out.println(enrollment);
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void completeEnrollment() {
        System.out.print("Enter enrollment ID: ");
        String input = scanner.nextLine().trim();
        Integer enrollmentId = InputValidator.parseInteger(input);

        if (enrollmentId == null) {
            System.out.println("Error: Invalid enrollment ID format.");
            return;
        }

        try {
            enrollmentService.completeEnrollment(enrollmentId);
            System.out.println("Enrollment marked as completed!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        System.out.print("Enter enrollment ID: ");
        String input = scanner.nextLine().trim();
        Integer enrollmentId = InputValidator.parseInteger(input);

        if (enrollmentId == null) {
            System.out.println("Error: Invalid enrollment ID format.");
            return;
        }

        try {
            enrollmentService.cancelEnrollment(enrollmentId);
            System.out.println("Enrollment cancelled successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteEnrollment() {
        System.out.print("Enter enrollment ID to delete: ");
        String input = scanner.nextLine().trim();
        Integer enrollmentId = InputValidator.parseInteger(input);

        if (enrollmentId == null) {
            System.out.println("Error: Invalid enrollment ID format.");
            return;
        }

        try {
            enrollmentService.deleteEnrollment(enrollmentId);
            System.out.println("Enrollment deleted successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
