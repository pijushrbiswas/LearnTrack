# LearnTrack - Design Notes

## Architecture

**5-Layer Design**:
```
UI (Main.java)
    ↓ depends on
Service Layer (StudentService, CourseService, EnrollmentService)
    ↓ depends on
Repository Layer (StudentRepository, CourseRepository, EnrollmentRepository)
    ↓ depends on
Entity Layer (Person, Student, Course, Enrollment)
    ↓
Cross-cutting: Constants, Enums, Exceptions, Utilities
```

**Layers**:
- **UI**: Menu navigation, input/output
- **Service**: Business logic (CRUD, validation)
- **Repository**: Data access abstraction (generic interface with ArrayList implementation)
- **Entity**: Domain objects with encapsulation
- **Cross-cutting**: Constants (MenuOptions, AppConstants), Enums (CourseStatus, EnrollmentStatus), Exceptions, Utils (IdGenerator, InputValidator)

## OOP Concepts

### Encapsulation
Private fields + public accessors (getters/setters):
```java
private String firstName;
public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }
```

### Inheritance
Student extends Person for code reuse:
```java
public class Student extends Person {
    private String batch;
    // Inherits: id, firstName, lastName, email
}
```

Constructor chaining with `super()`:
```java
public Student(int id, String firstName, String lastName, String email, String batch) {
    super(id, firstName, lastName, email);  // Call parent constructor
    this.batch = batch;
}
```

### Polymorphism
Method overriding - Student specializes parent behavior:
```java
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [" + batch + "]";
}
```

### Static Members
Shared state across instances (ID counters):
```java
private static int studentIdCounter = 100;  // Shared across all Student instances
public static int getNextStudentId() { return ++studentIdCounter; }
```

Enables: `StudentService.getNextStudentId()` without instantiation.

### Method Overloading
Multiple signatures for same operation:
```java
public Student addStudent(String firstName, String lastName, String batch)
public Student addStudent(String firstName, String lastName, String email, String batch)
```

Resolved at compile-time based on parameter types.

### Composition
Enrollment composition over inheritance—stores foreign keys:
```java
private int studentId;
private int courseId;
```

Avoids circular dependencies and maintains loose coupling.

## Collections & Generics

**ArrayList vs Array**:
- Dynamic resizing vs fixed size
- Type-safe with generics: `List<Student> students = new ArrayList<>();`
- Prevents `ClassCastException` at runtime (compile-time type checking)
- Built-in methods: `add()`, `remove()`, `contains()`, `isEmpty()`

**Usage in Repository**:
```java
public class StudentRepository implements Repository<Student, Integer> {
    private List<Student> students = new ArrayList<>();
}
```

## Repository Pattern

**Benefits**:
- Abstracts data access (ArrayList now, database later)
- Services don't depend on ArrayList directly
- Generic interface: `Repository<T, ID>` with CRUD methods
- Implementations swappable: `StudentRepository`, `DatabaseStudentRepository`, `FileRepository`

**Current Implementations**: In-memory ArrayList
**Future**: JPA/Hibernate, MongoDB, File I/O

## Enums

**Type Safety**:
```java
public enum CourseStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive");
    
    private final String displayName;
    CourseStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
```

Replaces `String status` or `boolean active` with compile-time validation.

**Benefits**:
- Compile-time type safety (no invalid values)
- Exhaustiveness checking in switch statements
- Self-documenting code

## Constants

Centralized configuration (AppConstants, MenuOptions):

```java
public class AppConstants {
    public static final int ID_STUDENT_START = 100;
    public static final int ID_COURSE_START = 200;
    public static final String ERROR_NOT_FOUND = "Entity not found";
}
```

- Single source of truth
- Easy global refactoring
- Configuration management

## Exception Handling

**Custom Exceptions**:
```java
public class EntityNotFoundException extends Exception {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
```

**Try-Catch Pattern**:
```java
try {
    Student student = studentService.getStudentById(id);
} catch (EntityNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

- More specific than generic `Exception`
- Business domain clarity
- Allows fine-grained error handling

## Validation

**InputValidator Utility**:
```java
public static Integer parseInteger(String input) {
    try {
        return Integer.parseInt(input);
    } catch (NumberFormatException e) {
        return null;
    }
}
```

- Centralized validation logic
- Reusable across application
- Consistent error handling

## Menu-Driven Architecture

Loop-based navigation:
```java
boolean running = true;
while (running) {
    displayMenu();
    String choice = scanner.nextLine();
    running = handleMenuChoice(choice);  // false to exit
}
```

- Demonstrates loop control (`while`, nested loops)
- Shows switch statement usage
- Real-world CLI pattern

## Design Decisions

| Decision | Rationale | Alternative |
|----------|-----------|-------------|
| ArrayList (no DB) | Focus on Core Java OOP | SQLite, MySQL |
| Static ID counters | Simple, demonstrates static members | UUID, DB sequences |
| Composition (studentId) | Loose coupling, avoid circular refs | Direct object references |
| Enum types | Type safety over strings | String-based status |
| Repository abstraction | Data access separation | Direct ArrayList in services |
| In-memory only | Learning focus, no persistence | File I/O, database |

## Key Learning Points

1. **Layered Architecture**: Separation of concerns (UI → Service → Repository → Entity)
2. **Generic Interfaces**: Repository<T, ID> for reusability
3. **Polymorphism**: Abstract behavior specialized in subclasses
4. **Static Members**: Class-level state vs instance state
5. **Exception Handling**: Custom exceptions for domain-specific errors
6. **Collections**: Type-safe ArrayList with generics
7. **Enums**: Type-safe alternatives to string/boolean constants
8. **Constants**: Single source of truth for configuration
9. **Composition**: Foreign keys instead of object embedding
10. **Validation**: Centralized input checking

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
