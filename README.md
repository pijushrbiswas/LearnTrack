# LearnTrack - Student & Course Management System

A console-based Student & Course Management System built with Core Java to demonstrate fundamental object-oriented programming concepts and best practices.

## 📚 Project Overview

LearnTrack is an educational project designed to teach core Java fundamentals through a practical, real-world application. It allows administrators to manage students, courses, and enrollments through an interactive menu-driven console interface.

### Learning Focus Areas
- ✅ Core Java syntax and OOP principles
- ✅ Package structure and access modifiers
- ✅ Encapsulation, Inheritance, and Polymorphism
- ✅ Method overloading and constructor overloading
- ✅ Static members and utility classes
- ✅ ArrayList for dynamic collections
- ✅ Exception handling (custom exceptions)
- ✅ Separation of concerns (Entity → Service → UI)
- ✅ Menu-driven console applications
- ✅ Clean code principles

## 📁 Project Structure

```
LearnTrack/
├── src/com/airtribe/learntrack/
│   ├── entity/
│   │   ├── Person.java          (Base class demonstrating inheritance)
│   │   ├── Student.java         (Extends Person, shows polymorphism)
│   │   ├── Course.java          (Encapsulation example)
│   │   └── Enrollment.java      (Composition example)
│   ├── service/
│   │   ├── StudentService.java  (Business logic for students)
│   │   ├── CourseService.java   (Business logic for courses)
│   │   └── EnrollmentService.java (Business logic for enrollments)
│   ├── exception/
│   │   ├── EntityNotFoundException.java
│   │   └── InvalidInputException.java
│   ├── util/
│   │   ├── IdGenerator.java     (Static ID generation)
│   │   └── InputValidator.java  (Input validation utilities)
│   └── ui/
│       └── Main.java            (Console UI and menu system)
├── docs/
│   ├── Setup_Instructions.md    (JDK setup and compilation guide)
│   ├── JVM_Basics.md            (Understanding JVM, JRE, JDK)
│   └── Design_Notes.md          (Architecture and design decisions)
└── README.md                    (This file)
```

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)**: Java 11 or higher
- **IDE** (Optional): IntelliJ IDEA, Eclipse, or VS Code with Java extension

### Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/pijushrbiswas/LearnTrack.git
   cd LearnTrack
   ```

2. **Compile the project**:
   ```bash
   mkdir -p bin
   javac -d bin src/com/airtribe/learntrack/**/*.java
   ```

3. **Run the application**:
   ```bash
   java -cp bin com.airtribe.learntrack.ui.Main
   ```

### Using an IDE

1. Open the project in IntelliJ IDEA or your preferred IDE
2. Mark `src` folder as Sources Root
3. Right-click on `Main.java` → Run
4. Interact with the menu-driven interface

For detailed setup instructions, see [docs/Setup_Instructions.md](docs/Setup_Instructions.md)

## 📋 Features

### Student Management
- ✅ Add new students
- ✅ View all students (with active/inactive status)
- ✅ Search student by ID
- ✅ Update student information
- ✅ Deactivate/Activate students
- ✅ Delete students (permanent removal)

### Course Management
- ✅ Add new courses
- ✅ View all courses
- ✅ Search course by ID
- ✅ Update course information
- ✅ Activate/Deactivate courses
- ✅ Delete courses

### Enrollment Management
- ✅ Enroll a student in a course
- ✅ View all enrollments
- ✅ View enrollments by student or course
- ✅ Mark enrollment as completed
- ✅ Cancel enrollment
- ✅ Prevent duplicate enrollments

## 🏗️ Architecture & Design

### Class Hierarchy

```
                    ┌──────────────┐
                    │    Person    │
                    │──────────────│
                    │ - id: int    │
                    │ - firstName  │
                    │ - lastName   │
                    │ - email      │
                    └──────────────┘
                           △
                           │ extends
                           │
                    ┌──────────────┐
                    │   Student    │
                    │──────────────│
                    │ - batch      │
                    │ - active     │
                    └──────────────┘
```

### Service Layer Pattern

```
┌─────────────────────────────────────────────────┐
│              Main.java (UI Layer)               │
│  - Menu navigation                              │
│  - User input/output                            │
└──────────────────┬──────────────────────────────┘
                   │ uses
        ┌──────────┴──────────┐
        │                     │
┌───────▼────────┐  ┌────────▼────────┐
│StudentService  │  │CourseService    │
│──────────────  │  │────────────────  │
│+ addStudent()  │  │+ addCourse()     │
│+ getStudentById│  │+ getCourseById() │
│+ updateStudent │  │+ updateCourse()  │
└────────────────┘  └──────────────────┘
        │ uses              │ uses
    ┌───▼────────────────────▼──┐
    │   Entity Layer            │
    │ ┌─────────┬──────┐        │
    │ │ Student │Course│        │
    │ └─────────┴──────┘        │
    └──────────────────────────┘
```

## 💡 Key OOP Concepts Demonstrated

### 1. **Encapsulation**
Private fields with public getters/setters
```java
private String firstName;
public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }
```

### 2. **Inheritance**
Student extends Person, inheriting common attributes
```java
public class Student extends Person {
    private String batch;
    // Inherits: id, firstName, lastName, email
}
```

### 3. **Polymorphism**
Method overriding - Student specializes `getDisplayName()`
```java
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [Batch: " + batch + "]";
}
```

### 4. **Static Members**
ID generation using static counters
```java
public class IdGenerator {
    private static int studentIdCounter = 100;
    
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }
}
```

### 5. **Method Overloading**
Multiple versions of addStudent with different parameters
```java
public Student addStudent(String firstName, String lastName, String batch)
public Student addStudent(String firstName, String lastName, String email, String batch)
```

### 6. **Collections (ArrayList)**
Dynamic storage of objects
```java
private List<Student> students = new ArrayList<>();
```

## 🔍 Exception Handling

The application demonstrates try-catch blocks and custom exceptions:

```java
try {
    Student student = studentService.getStudentById(id);
    System.out.println(student);
} catch (EntityNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

Custom exceptions:
- `EntityNotFoundException` - When a student, course, or enrollment is not found
- `InvalidInputException` - When input validation fails

## 📝 Menu System

**Main Menu**
```
--- Main Menu ---
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
```

Each menu provides CRUD operations with proper error handling and user feedback.

## 💻 Sample Usage

```
Add a Student:
  → Select "1. Student Management"
  → Select "1. Add Student"
  → Enter: John (first name)
  → Enter: Doe (last name)
  → Enter: john.doe@example.com (email)
  → Enter: BATCH-2024 (batch)
  → Student added successfully! Student ID: 101

Search Student:
  → Select "1. Student Management"
  → Select "3. Search Student by ID"
  → Enter: 101
  → Displays: Student{id=101, firstName='John', ...}

Enroll Student:
  → Select "3. Enrollment Management"
  → Select "1. Enroll Student in Course"
  → Enter: 101 (student ID)
  → Enter: 201 (course ID)
  → Student enrolled successfully! Enrollment ID: 301
```

## 📚 Documentation

- **[Setup_Instructions.md](docs/Setup_Instructions.md)** - JDK installation and compilation guide
- **[JVM_Basics.md](docs/JVM_Basics.md)** - Understanding JVM, JRE, and JDK
- **[Design_Notes.md](docs/Design_Notes.md)** - Architecture, design decisions, and OOP principles

## 🧪 Testing

### Manual Testing
1. Compile: `javac -d bin src/com/airtribe/learntrack/**/*.java`
2. Run: `java -cp bin com.airtribe.learntrack.ui.Main`
3. Test all menu options and error scenarios

### Test Scenarios
- ✅ Add students with/without email
- ✅ Search by valid and invalid IDs
- ✅ Update student/course information
- ✅ Enroll students in courses
- ✅ Prevent duplicate enrollments
- ✅ Test invalid inputs (non-numeric IDs, empty names)
- ✅ Deactivate and reactivate entities

## 🔨 Build & Compilation

```bash
# Compile all Java files into bin directory
javac -d bin src/com/airtribe/learntrack/**/*.java

# Run the application
java -cp bin com.airtribe.learntrack.ui.Main
```

**Note**: The `**` glob pattern requires bash 4+. On Windows, use:
```bash
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
```

## 📊 Marks Breakdown (100 Total)

| Component | Marks | Status |
|-----------|-------|--------|
| Environment Setup & JVM Understanding | 10 | ✅ |
| Package Structure & Basics | 10 | ✅ |
| Core OOP Implementation (Entities) | 15 | ✅ |
| Inheritance & Polymorphism | 10 | ✅ |
| Static & Utility Classes | 15 | ✅ |
| Menu & Console UI | 25 | ✅ |
| Exception Handling | 10 | ✅ |
| Documentation & Clean Code | 5 | ✅ |

## 🎯 Learning Outcomes

After completing this project, you should be comfortable with:

- ✅ Java project structure and packages
- ✅ Creating classes with proper encapsulation
- ✅ Using inheritance to model relationships
- ✅ Implementing polymorphism through method overriding
- ✅ Method and constructor overloading
- ✅ Static members for shared state
- ✅ ArrayList for dynamic data storage
- ✅ Custom exceptions and try-catch blocks
- ✅ Building menu-driven console applications
- ✅ Separation of concerns (Entity → Service → UI)
- ✅ Clean code principles and best practices

## 🚀 Future Enhancements

- Add file persistence (JSON/CSV)
- Implement database integration (SQLite/MySQL)
- Add enum types for enrollment status
- Create unit tests with JUnit
- Add search/filter capabilities
- Implement user authentication
- Generate reports and statistics
- Add logging framework
- Implement input validation with exceptions

## 📄 License

This project is for educational purposes.

## 🤝 Author

**Pijush Biswas**

Repository: [GitHub Link](https://github.com/pijushrbiswas/LearnTrack)

---

**Last Updated**: July 31, 2024

