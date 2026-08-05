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
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\repository\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\constants\*.java src\com\airtribe\learntrack\enums\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Project Snapshot

### ✅ Completed (100 marks)

**Environment Setup (10 marks)**
- JDK setup & compilation verified
- Setup_Instructions.md + JVM_Basics.md

**Package Structure (10 marks)**
- 9 packages with proper access modifiers
- Static ID generation in IdGenerator

**OOP Implementation (40 marks)**
- Person (base) → Student (extends) inheritance
- Course, Enrollment entities with encapsulation
- Parameterized constructors & constructor overloading
- Private fields + public accessors

**Application Logic (25 marks)**
- Menu-driven console UI (Main.java, 500+ LOC)
- Student: CRUD + activate/deactivate
- Course: CRUD + activate/deactivate
- Enrollment: enroll, view, complete, cancel
- ArrayList for in-memory storage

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

### Enterprise Features (Phase 2)

**Repository Pattern**
- Generic `Repository<T, ID>` interface
- StudentRepository, CourseRepository, EnrollmentRepository
- Scalable architecture (ArrayList → Database)

**Type-Safe Enums**
- `CourseStatus` (ACTIVE, INACTIVE)
- `EnrollmentStatus` (ACTIVE, COMPLETED, CANCELLED)
- `fromString()` converters, `getDisplayName()` methods

**Constants Management**
- `AppConstants`: Configuration values (ID ranges, messages)
- `MenuOptions`: All UI text & prompts
- Single source of truth

### Code Metrics

- 20 Java files, 9 packages, ~2,680 LOC
- 4 entities, 3 services, 4 repositories
- 2 custom exceptions, 2 utilities
- 2 enum types, 2 constant files, 1 UI class
- 120+ methods total
- 0 external dependencies (pure Core Java)

## Architecture

```
UI Layer          Main.java (menu loop)
    ↓
Service Layer     StudentService, CourseService, EnrollmentService
    ↓
Repository Layer  StudentRepository, CourseRepository, EnrollmentRepository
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
| Enums | CourseStatus.ACTIVE, EnrollmentStatus.COMPLETED |
| Exception Handling | try-catch with EntityNotFoundException |
| Repository Pattern | Data access abstraction via interface |
| Constants | MenuOptions, AppConstants for configuration |

## Documentation Files

- [README.md](../README.md) - Project overview & architecture
- [docs/Setup_Instructions.md](Setup_Instructions.md) - JDK setup & compilation
- [docs/JVM_Basics.md](JVM_Basics.md) - JVM, JRE, JDK, bytecode
- [docs/Design_Notes.md](Design_Notes.md) - OOP concepts & design patterns

## Features Overview

**Student Management**
- Add/view/search/update/deactivate/activate/delete

**Course Management**
- Add/view/search/update/activate/deactivate/delete

**Enrollment Management**
- Enroll student in course
- View enrollments (all/by student/by course)
- Mark enrollment complete/cancelled
- Prevent duplicates

## Next Steps

- Database integration (replace ArrayList repositories)
- JUnit test suite (services/repositories easily testable)
- REST API wrapper (services already decoupled from UI)
- File persistence (JSON/CSV export/import)
- Advanced features (reporting, advanced search, authentication)
