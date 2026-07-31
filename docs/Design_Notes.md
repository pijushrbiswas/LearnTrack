# LearnTrack - Design Notes

## Project Overview
LearnTrack is a console-based Student & Course Management System designed to teach core Java fundamentals. This document explains the design decisions, architecture, and key learning concepts implemented in this project.

## Architecture & Package Structure

```
com.airtribe.learntrack/
├── entity/           → Data models (Student, Course, Enrollment, Person)
├── service/          → Business logic (StudentService, CourseService, EnrollmentService)
├── exception/        → Custom exceptions (EntityNotFoundException, InvalidInputException)
├── util/             → Utility classes (IdGenerator, InputValidator)
└── ui/               → User interface (Main.java)
```

### Separation of Concerns
The project follows a clear separation of concerns:
- **Entity Layer**: Contains data models with getters, setters, and toString methods
- **Service Layer**: Encapsulates all business logic (CRUD operations, validations)
- **UI Layer**: Handles user interaction and menu navigation
- **Utility Layer**: Provides reusable helper functions

This separation makes the code modular, testable, and maintainable.

---

## OOP Principles Demonstrated

### 1. Encapsulation
**Where**: All entity classes (Student, Course, Enrollment, Person)

**How**: 
- Private fields with public getters and setters
- Example: `private String firstName; public String getFirstName() { ... }`
- This protects internal state and allows controlled access

**Why**: 
- Prevents direct modification of object state
- Allows validation and side effects in setters
- Hides implementation details

### 2. Inheritance
**Where**: `Student extends Person`

**How**:
```java
public class Person {
    protected int id;
    protected String firstName;
    // ...
}

public class Student extends Person {
    private String batch;
    // ...
}
```

**Benefits Gained**:
- Code reusability: Student inherits id, firstName, lastName, email from Person
- Hierarchy: Demonstrates IS-A relationship (Student IS-A Person)
- Constructor chaining with `super()` keyword

### 3. Polymorphism
**Where**: Method overriding in Student class

**How**: `Student` overrides `getDisplayName()` from `Person`
```java
// Person class
public String getDisplayName() {
    return firstName + " " + lastName;
}

// Student class
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [Batch: " + batch + "]";
}
```

**Why**: Different types behave differently; Student adds batch info to display name

### 4. Method Overloading
**Where**: Service classes and entity constructors

**Example**: `StudentService.addStudent()` has two versions
```java
public Student addStudent(String firstName, String lastName, String email, String batch)
public Student addStudent(String firstName, String lastName, String batch) // no email
```

**Why**: Allows flexible API; callers can use minimal or full parameters

### 5. Static Members
**Where**: `IdGenerator` utility class and service classes

**How**:
```java
public class IdGenerator {
    private static int studentIdCounter = 100;  // shared across all instances
    
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }
}
```

**Why Used**:
- ID counters should not be instance-specific; they're system-wide
- Static methods can be called without creating an object
- Demonstrates understanding of class vs instance variables

### 6. Composition
**Where**: `Enrollment` class references Student and Course by ID

**How**: Enrollment stores `studentId` and `courseId` rather than full objects
```java
private int studentId;
private int courseId;
```

**Why**: 
- Avoids circular dependencies
- Maintains loose coupling between classes
- Realistic database-like design

---

## Collections Usage

### ArrayList vs Array
**Why ArrayList instead of Array**:

1. **Dynamic Size**: ArrayList grows as needed; arrays have fixed size
   ```java
   List<Student> students = new ArrayList<>();
   students.add(new Student(...)); // Can add unlimited students
   ```

2. **Built-in Methods**: ArrayList provides convenient methods
   - `add()`, `remove()`, `contains()`, `isEmpty()`
   - These would require manual implementation with arrays

3. **Type Safety**: ArrayList with generics provides compile-time type checking
   ```java
   List<Student> students = new ArrayList<>();  // Type-safe
   // students.add("invalid string"); // Would not compile
   ```

4. **Memory Efficiency**: ArrayList optimally manages memory allocation

**Example in Code**:
```java
// StudentService uses ArrayList internally
private List<Student> students = new ArrayList<>();

// Methods leverage ArrayList functionality
public List<Student> getAllStudents() {
    return new ArrayList<>(students); // Returns a copy for immutability
}
```

---

## Exception Handling

### Custom Exceptions
**EntityNotFoundException**: Thrown when a student, course, or enrollment is not found
```java
try {
    Student student = studentService.getStudentById(id);
} catch (EntityNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

**Why Custom Exceptions**:
- More specific than generic exceptions
- Business domain clarity
- Better error handling flow

### Input Validation Exceptions
**InvalidInputException**: Thrown for invalid input (e.g., negative duration)

**Exception Handling Pattern**:
```java
try {
    // User input parsing
    Integer duration = InputValidator.parseInteger(input);
    if (duration == null || duration <= 0) {
        System.out.println("Error: Invalid input");
        return;
    }
} catch (NumberFormatException e) {
    System.out.println("Error: Could not parse input");
}
```

---

## Control Flow

### Menu-Driven Architecture
The application uses nested loops and switch statements for menu navigation:

```java
boolean running = true;
while (running) {
    displayMainMenu();
    String choice = scanner.nextLine();
    running = handleMainMenuChoice(choice); // Returns false to exit
}
```

### Why This Approach**:
- Familiar to beginners
- Demonstrates loop control (`while`, nested loops)
- Shows switch statement usage
- Real-world application pattern for CLI tools

---

## Key Design Decisions

### 1. In-Memory Storage
**Decision**: Use ArrayList instead of database
**Why**: Focus on core Java OOP, not SQL or persistence
**Trade-off**: Data is lost when application terminates

### 2. ID Generation
**Decision**: Static counters instead of UUID or database sequences
**Why**: Simple, demonstrates static members, suitable for learning
**Future**: Could be replaced with UUID or database sequences

### 3. No Delete Cascade
**Decision**: Enrollments persist even if student/course is deleted
**Why**: Keeps logic simple for learning purposes
**Future**: Could implement cascade deletion or soft deletes

### 4. String-Based Enrollment Status
**Decision**: "ACTIVE", "COMPLETED", "CANCELLED" as strings (not enum)
**Why**: Enums are advanced; strings work fine for fundamental learning
**Future**: Could use Java enums for type safety

### 5. Direct Service Access in UI
**Decision**: Main class creates service instances directly
**Why**: Demonstrates DI is not needed for small projects
**Future**: Could implement dependency injection for larger apps

---

## Testing & Validation

### InputValidator Usage
Provides reusable validation methods:
```java
InputValidator.isValidString(input)    // Checks non-null, non-empty
InputValidator.isValidEmail(email)     // Basic email validation
InputValidator.isPositive(number)      // Checks > 0
InputValidator.parseInteger(string)    // Safe parsing returns null on error
```

### Error Handling in Main
```java
try {
    // Operation that might throw EntityNotFoundException
} catch (EntityNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

---

## Clean Code Practices

### 1. Meaningful Names
✓ `addStudent()` → Clear intent
✓ `getEnrollmentsByStudentId()` → Descriptive
✗ `func1()` or `doWork()` → Vague

### 2. Small, Focused Methods
✓ `enrollStudent()` → Single responsibility
✓ `completeEnrollment()` → Does one thing well
✗ Large methods that do multiple things

### 3. DRY (Don't Repeat Yourself)
- Common validation logic in `InputValidator`
- Common menu patterns reused in service menus
- ID generation centralized in `IdGenerator`

### 4. Consistent Formatting
- Standard naming conventions (camelCase for methods, PascalCase for classes)
- Proper indentation
- Meaningful comments where needed

### 5. Single Responsibility Principle
- Entity classes: Only represent data
- Service classes: Only contain business logic
- UI class: Only handles presentation and user interaction

---

## Future Enhancements

1. **File Persistence**: Save/load data from JSON or CSV files
2. **Enum Types**: Use enums for enrollment status (ACTIVE, COMPLETED, CANCELLED)
3. **Search Features**: Filter students by batch, courses by name
4. **Validation Improvements**: More robust email and input validation
5. **Reports**: Generate statistics (students per course, courses per student)
6. **Authentication**: Add user login system
7. **Database**: Replace ArrayList with SQL database for persistence
8. **Unit Tests**: Add JUnit tests for service classes
9. **Logging**: Add proper logging instead of System.out
10. **Error Recovery**: More graceful error handling and recovery

---

## Key Learning Outcomes

By studying this project, you will understand:

✓ How to organize Java projects into packages
✓ Encapsulation through private fields and public accessors
✓ Inheritance and method overriding
✓ Polymorphism in action
✓ Method overloading for flexible APIs
✓ Static members for shared state
✓ ArrayList for dynamic collections
✓ Custom exceptions for domain-specific errors
✓ Try-catch blocks for error handling
✓ Menu-driven console applications
✓ Separation of concerns (entity, service, UI)
✓ Clean code principles and best practices

---

## Compilation & Execution

**Compile**:
```bash
javac -d bin src/com/airtribe/learntrack/**/*.java
```

**Run**:
```bash
java -cp bin com.airtribe.learntrack.ui.Main
```

**Expected Output**: Interactive menu-driven console application
