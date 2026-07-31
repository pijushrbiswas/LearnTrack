package com.airtribe.learntrack.constants;

/**
 * Menu options and prompts for the LearnTrack system.
 * Centralizes all user-facing menu text and options.
 */
public class MenuOptions {
    // Prevent instantiation
    private MenuOptions() {
    }

    // Main Menu
    public static final String MAIN_MENU_TITLE = "--- Main Menu ---";
    public static final String MAIN_MENU_STUDENTS = "1. Student Management";
    public static final String MAIN_MENU_COURSES = "2. Course Management";
    public static final String MAIN_MENU_ENROLLMENTS = "3. Enrollment Management";
    public static final String MAIN_MENU_EXIT = "4. Exit";

    // Student Management Menu
    public static final String STUDENT_MENU_TITLE = "--- Student Management ---";
    public static final String STUDENT_MENU_ADD = "1. Add Student";
    public static final String STUDENT_MENU_VIEW_ALL = "2. View All Students";
    public static final String STUDENT_MENU_SEARCH = "3. Search Student by ID";
    public static final String STUDENT_MENU_UPDATE = "4. Update Student";
    public static final String STUDENT_MENU_DEACTIVATE = "5. Deactivate Student";
    public static final String STUDENT_MENU_ACTIVATE = "6. Activate Student";
    public static final String STUDENT_MENU_DELETE = "7. Delete Student";
    public static final String STUDENT_MENU_BACK = "8. Back to Main Menu";

    // Course Management Menu
    public static final String COURSE_MENU_TITLE = "--- Course Management ---";
    public static final String COURSE_MENU_ADD = "1. Add Course";
    public static final String COURSE_MENU_VIEW_ALL = "2. View All Courses";
    public static final String COURSE_MENU_SEARCH = "3. Search Course by ID";
    public static final String COURSE_MENU_UPDATE = "4. Update Course";
    public static final String COURSE_MENU_DEACTIVATE = "5. Deactivate Course";
    public static final String COURSE_MENU_ACTIVATE = "6. Activate Course";
    public static final String COURSE_MENU_DELETE = "7. Delete Course";
    public static final String COURSE_MENU_BACK = "8. Back to Main Menu";

    // Enrollment Management Menu
    public static final String ENROLLMENT_MENU_TITLE = "--- Enrollment Management ---";
    public static final String ENROLLMENT_MENU_ENROLL = "1. Enroll Student in Course";
    public static final String ENROLLMENT_MENU_VIEW_ALL = "2. View All Enrollments";
    public static final String ENROLLMENT_MENU_VIEW_STUDENT = "3. View Student Enrollments";
    public static final String ENROLLMENT_MENU_VIEW_COURSE = "4. View Course Enrollments";
    public static final String ENROLLMENT_MENU_COMPLETE = "5. Complete Enrollment";
    public static final String ENROLLMENT_MENU_CANCEL = "6. Cancel Enrollment";
    public static final String ENROLLMENT_MENU_DELETE = "7. Delete Enrollment";
    public static final String ENROLLMENT_MENU_BACK = "8. Back to Main Menu";

    // Input Prompts
    public static final String PROMPT_CHOICE = "Enter your choice: ";
    public static final String PROMPT_FIRST_NAME = "Enter first name: ";
    public static final String PROMPT_LAST_NAME = "Enter last name: ";
    public static final String PROMPT_EMAIL = "Enter email: ";
    public static final String PROMPT_BATCH = "Enter batch: ";
    public static final String PROMPT_COURSE_NAME = "Enter course name: ";
    public static final String PROMPT_DESCRIPTION = "Enter course description: ";
    public static final String PROMPT_DURATION = "Enter duration (weeks): ";
    public static final String PROMPT_STUDENT_ID = "Enter student ID: ";
    public static final String PROMPT_COURSE_ID = "Enter course ID: ";
    public static final String PROMPT_ENROLLMENT_ID = "Enter enrollment ID: ";
    public static final String PROMPT_UPDATE_FIRST_NAME = "Enter new first name: ";
    public static final String PROMPT_UPDATE_LAST_NAME = "Enter new last name: ";
    public static final String PROMPT_UPDATE_EMAIL = "Enter new email: ";
    public static final String PROMPT_UPDATE_BATCH = "Enter new batch: ";
    public static final String PROMPT_UPDATE_COURSE_NAME = "Enter new course name: ";
    public static final String PROMPT_UPDATE_DESCRIPTION = "Enter new description: ";
    public static final String PROMPT_UPDATE_DURATION = "Enter new duration (weeks): ";

    // Header Messages
    public static final String HEADER_WELCOME = "===================================";
    public static final String HEADER_APP_TITLE = "   Welcome to LearnTrack System    ";
    public static final String HEADER_GOODBYE = "Thank you for using LearnTrack. Goodbye!";

    // Data Display Messages
    public static final String MSG_NO_STUDENTS = "No students found.";
    public static final String MSG_NO_COURSES = "No courses found.";
    public static final String MSG_NO_ENROLLMENTS = "No enrollments found.";
    public static final String MSG_TOTAL_STUDENTS = "Total: %d students";
    public static final String MSG_TOTAL_COURSES = "Total: %d courses";
    public static final String MSG_TOTAL_ENROLLMENTS = "Total: %d enrollments";

    // Section Headers
    public static final String HEADER_STUDENT_DETAILS = "--- Student Details ---";
    public static final String HEADER_COURSE_DETAILS = "--- Course Details ---";
    public static final String HEADER_ALL_STUDENTS = "--- All Students ---";
    public static final String HEADER_ALL_COURSES = "--- All Courses ---";
    public static final String HEADER_ALL_ENROLLMENTS = "--- All Enrollments ---";

    // Invalid Option
    public static final String MSG_INVALID_OPTION = "Invalid option. Please try again.";
}
