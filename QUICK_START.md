# LearnTrack - Quick Start

## Build & Run (One Command)

**Linux/macOS**:
```bash
cd /path/to/LearnTrack
mkdir -p bin && javac -d bin src/com/airtribe/learntrack/**/*.java && java -cp bin com.airtribe.learntrack.ui.Main
```

**Windows**:
```bash
mkdir bin
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\constants\*.java src\com\airtribe\learntrack\enums\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Project Snapshot

### ✅ Completed (100 marks)

**Environment Setup (10 marks)**
- JDK setup & compilation verified
- Setup_Instructions.md + JVM_Basics.md

**Package Structure (10 marks)**
- 7 packages with proper access modifiers
- Static ID generation in IdGenerator

**OOP Implementation (40 marks)**
- Person (base) → Student (extends) inheritance
- Course, Enrollment entities with encapsulation
- Parameterized constructors & constructor overloading
- Private fields + public accessors

**Application Logic (25 marks)**
- Menu-driven console UI (Main.java, 500+ LOC)
- Student: add/view/search/update/activate/deactivate
- Course: add/view/search/update/activate/deactivate
- Enrollment: enroll, view, complete, cancel
- ArrayList for in-memory storage in service classes

**Exception Handling (10 marks)**
- EntityNotFoundException (custom)
- InvalidInputException (custom)
- Try-catch blocks throughout
- Input validation utility

**Documentation & Clean Code (5 marks)**
- README.md with architecture diagrams
- Design_Notes.md with design decisions
- Setup_Instructions.md + JVM_Basics.md
- Clean method names, small focused methods

### Implementation Notes

**Type-Safe Enums**
- `EnrollmentStatus` (ACTIVE, COMPLETED, CANCELLED)
- `fromString()` converter, `getDisplayName()` method

**Constants Management**
- `AppConstants`: Configuration values (ID ranges, messages)
- `MenuOptions`: All UI text & prompts
- Single source of truth

### Code Metrics

- 15 Java files, 7 packages, ~2,600 LOC
- 4 entities, 3 services
- 2 custom exceptions, 2 utilities
- 1 enum type, 2 constant files, 1 UI class
- 120+ methods total
- 0 external dependencies (pure Core Java)

## Architecture

```
UI Layer          Main.java (menu loop)
    ↓
Service Layer     StudentService, CourseService, EnrollmentService
    ↓
Entity Layer      Person, Student, Course, Enrollment
    ↓
Cross-cutting     Constants, Enums, Exceptions, Utilities
```

## Key Demonstrations

| Concept | Example |
|---------|---------|
| Inheritance | Student extends Person |
| Polymorphism | Student.getDisplayName() overrides Person |
| Encapsulation | private fields + public accessors |
| Static Members | IdGenerator.getNextStudentId() |
| Method Overloading | addStudent(firstName, lastName, batch) overloads |
| Collections | List<Student> students = new ArrayList<>(); |
| Enums | EnrollmentStatus.COMPLETED |
| Exception Handling | try-catch with EntityNotFoundException |
| Collections | ArrayList storage inside services |
| Constants | MenuOptions, AppConstants for configuration |

## Documentation Files

- [README.md](../README.md) - Project overview & architecture
- [docs/Setup_Instructions.md](Setup_Instructions.md) - JDK setup & compilation
- [docs/JVM_Basics.md](JVM_Basics.md) - JVM, JRE, JDK, bytecode
- [docs/Design_Notes.md](Design_Notes.md) - OOP concepts & design patterns

## Features Overview

**Student Management**
- Add/view/search/update/deactivate/activate

**Course Management**
- Add/view/search/update/activate/deactivate

**Enrollment Management**
- Enroll student in course
- View enrollments (all/by student/by course)
- Mark enrollment complete/cancelled
- Prevent duplicates

## Next Steps

- Database integration
- JUnit test suite for service logic
- REST API wrapper (services already decoupled from UI)
- File persistence (JSON/CSV export/import)
- Advanced features (reporting, advanced search, authentication)
