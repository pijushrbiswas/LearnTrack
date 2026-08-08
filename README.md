# LearnTrack - Student & Course Management System

Core Java console application demonstrating OOP principles, collections, and a service-based architecture with in-memory `ArrayList` storage.

## Features
- **Student Management**: Add, view, search, update, deactivate, and activate students
- **Course Management**: Add, view, search, update, deactivate, and activate courses
- **Enrollment System**: Enroll, view, complete, and cancel enrollments
- **Storage**: In-memory `ArrayList` collections managed directly in the service layer
- **Exception Handling**: Custom exceptions with try-catch blocks

## Project Structure

```
src/com/airtribe/learntrack/
├── entity/           → Person (base), Student, Course, Enrollment
├── service/          → StudentService, CourseService, EnrollmentService
├── exception/        → EntityNotFoundException, InvalidInputException
├── constants/        → AppConstants, MenuOptions
├── enums/            → EnrollmentStatus
├── util/             → IdGenerator (static counters), InputValidator
└── ui/               → Main.java (menu loop)
```

## Compile & Run

```bash
mkdir -p bin
javac -d bin src/com/airtribe/learntrack/**/*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Architecture

**4-Layer Design**:
1. **UI Layer** (Main.java) - Menu navigation
2. **Service Layer** - Business logic (StudentService, CourseService, EnrollmentService)
3. **Entity Layer** - Domain objects (Student, Course, Enrollment)
4. **Cross-cutting** - Constants, Enums, Exceptions, Utils

## Class Diagram

```mermaid
classDiagram
    class Person {
      -int id
      -String firstName
      -String lastName
      -String email
      +getDisplayName() String
    }

    class Student {
      -String batch
      -boolean active
    }

    class Course {
      -int id
      -String courseName
      -String description
      -int durationInWeeks
      -boolean active
    }

    class Enrollment {
      -int id
      -int studentId
      -int courseId
      -LocalDate enrollmentDate
      -EnrollmentStatus status
    }

    class EnrollmentStatus {
      <<enumeration>>
      ACTIVE
      COMPLETED
      CANCELLED
    }

    class StudentService {
      -List~Student~ students
    }

    class CourseService {
      -List~Course~ courses
    }

    class EnrollmentService {
      -List~Enrollment~ enrollments
      -StudentService studentService
      -CourseService courseService
    }

    class Main
    class InputValidator
    class IdGenerator
    class EntityNotFoundException
    class InvalidInputException

    Person <|-- Student
    Enrollment --> EnrollmentStatus

    StudentService o-- "0..*" Student
    CourseService o-- "0..*" Course
    EnrollmentService o-- "0..*" Enrollment

    EnrollmentService --> StudentService
    EnrollmentService --> CourseService

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    Main ..> InputValidator

    Student ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator

    StudentService ..> InputValidator
    CourseService ..> InputValidator

    StudentService ..> EntityNotFoundException
    StudentService ..> InvalidInputException
    CourseService ..> EntityNotFoundException
    CourseService ..> InvalidInputException
    EnrollmentService ..> EntityNotFoundException
    EnrollmentService ..> InvalidInputException
```

## OOP Concepts

**Encapsulation**: Private fields + public accessors
```java
private String firstName;
public String getFirstName() { return firstName; }
```

**Inheritance**: Student extends Person
```java
public class Student extends Person { /* ... */ }
```

**Polymorphism**: Method overriding in Student
```java
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [" + batch + "]";
}
```

**Static Members**: ID counters in IdGenerator
```java
private static int studentIdCounter = 100;
public static int getNextStudentId() { return ++studentIdCounter; }
```

**Method Overloading**: Multiple addStudent() signatures
```java
public Student addStudent(String firstName, String lastName, String batch)
public Student addStudent(String firstName, String lastName, String email, String batch)
```

**Collections**: Type-safe ArrayList with generics
```java
List<Student> students = new ArrayList<>();
```

**Enums**: Type-safe enrollment status values
```java
public enum EnrollmentStatus { ACTIVE, COMPLETED, CANCELLED; }
```

## Exception Handling

Custom exceptions with try-catch:
```java
try {
    Student student = studentService.getStudentById(id);
} catch (EntityNotFoundException e) {
    System.out.println("Student not found: " + e.getMessage());
}
```

## In-Memory Storage

The application stores data directly in `ArrayList` collections inside:
- `StudentService`
- `CourseService`
- `EnrollmentService`

## Design Patterns

- **Service Pattern**: Business logic isolation
- **Composition**: Enrollment composition over inheritance
- **Collections**: Service-owned `ArrayList` storage

## Documentation

- [Setup_Instructions.md](docs/Setup_Instructions.md) - JDK setup, compilation
- [JVM_Basics.md](docs/JVM_Basics.md) - JVM, JRE, JDK, bytecode
- [Design_Notes.md](docs/Design_Notes.md) - Architecture, design decisions

## Build & Run

**Linux/macOS** (bash 4+):
```bash
javac -d bin src/com/airtribe/learntrack/**/*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

**Windows**:
```bash
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\constants\*.java src\com\airtribe\learntrack\enums\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Code Metrics

- 15 Java files, 7 packages
- ~2,680 LOC
- 120+ methods
- 4 entity classes, 3 services, 2 custom exceptions, 2 utility classes, 1 enum, 2 constants files, 1 UI class