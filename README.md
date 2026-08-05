# LearnTrack - Student & Course Management System

Core Java console application demonstrating OOP principles, collections, and service-based architecture.

## Features
- **Student Management**: CRUD operations with encapsulated Person/Student hierarchy
- **Course Management**: Type-safe enrollment states via CourseStatus enum
- **Enrollment System**: Composition-based design with EnrollmentStatus enum
- **Repository Pattern**: Abstract data access layer for scalability
- **Exception Handling**: Custom exceptions with try-catch blocks

## Project Structure

```
src/com/airtribe/learntrack/
├── entity/           → Person (base), Student, Course, Enrollment
├── service/          → StudentService, CourseService, EnrollmentService
├── repository/       → Repository<T,ID> interface + implementations
├── exception/        → EntityNotFoundException, InvalidInputException
├── constants/        → AppConstants, MenuOptions
├── enums/            → CourseStatus, EnrollmentStatus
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

**5-Layer Design**:
1. **UI Layer** (Main.java) - Menu navigation
2. **Service Layer** - Business logic (StudentService, CourseService, EnrollmentService)
3. **Repository Layer** - Data access abstraction (StudentRepository, CourseRepository, EnrollmentRepository)
4. **Entity Layer** - Domain objects (Student, Course, Enrollment)
5. **Cross-cutting** - Constants, Enums, Exceptions, Utils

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

**Enums**: Type-safe status values
```java
public enum CourseStatus { ACTIVE("Active"), INACTIVE("Inactive"); }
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

## Repository Pattern

Generic `Repository<T, ID>` interface:
- Abstract data access layer
- Allows ArrayList→Database migration without service changes
- Implementations: StudentRepository, CourseRepository, EnrollmentRepository

## Design Patterns

- **Service Pattern**: Business logic isolation
- **Repository Pattern**: Data access abstraction (generic interface + implementations)
- **Composition**: Enrollment composition over inheritance
- **Dependency Injection**: Services inject repositories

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
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\repository\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\constants\*.java src\com\airtribe\learntrack\enums\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Code Metrics

- 20 Java files, 9 packages
- ~2,680 LOC
- 120+ methods
- 4 entity classes, 3 services, 4 repositories, 2 custom exceptions, 2 utility classes, 2 enums, 2 constants files, 1 UI class