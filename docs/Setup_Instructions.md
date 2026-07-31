# LearnTrack - Setup Instructions

## JDK Installation & Configuration

### JDK Version Used
- **Version**: Java 11 (LTS) or higher
- **Vendor**: OpenJDK (recommended) or Oracle JDK

### Installation Steps (macOS)

```bash
# Using Homebrew
brew install openjdk

# Verify installation
java -version
javac -version
```

### Installation Steps (Windows)

1. Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.java.net/)
2. Run the installer and follow the installation wizard
3. Set `JAVA_HOME` environment variable:
   - Right-click "This PC" → Properties → Advanced system settings → Environment Variables
   - Create new variable: `JAVA_HOME = C:\Program Files\Java\jdk-11` (adjust version as needed)
4. Add to PATH: `%JAVA_HOME%\bin`

### Installation Steps (Linux)

```bash
# Ubuntu/Debian
sudo apt-get install openjdk-11-jdk

# Fedora/RHEL
sudo dnf install java-11-openjdk-devel

# Verify
java -version
javac -version
```

## Compiling and Running LearnTrack

### Using IDE (IntelliJ IDEA recommended)

1. Open the project in IntelliJ IDEA
2. Mark `src` folder as Sources Root
3. Right-click on `Main.java` → Run or click the Run button
4. To compile: Build → Build Project (Ctrl+F9)

### Using Terminal

```bash
# Navigate to project root
cd /path/to/LearnTrack

# Compile all Java files
javac -d bin src/com/airtribe/learntrack/**/*.java

# Run the application
java -cp bin com.airtribe.learntrack.ui.Main
```

## Hello World Verification

Create a simple `HelloWorld.java` in the project root:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, Java World!");
    }
}
```

Compile and run:
```bash
javac HelloWorld.java
java HelloWorld
```

Expected output:
```
Hello, Java World!
```

## Project Structure

```
LearnTrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/          (Student, Course, Enrollment, Person)
│       ├── service/         (StudentService, CourseService, EnrollmentService)
│       ├── exception/       (Custom exceptions)
│       ├── util/            (IdGenerator, InputValidator)
│       └── ui/              (Main.java - Console UI)
├── bin/                     (Compiled .class files)
├── docs/                    (Documentation)
└── README.md               (Project overview)
```

## Troubleshooting

**Issue**: `javac: command not found`
- **Solution**: Ensure JAVA_HOME is set and `bin` directory is in PATH

**Issue**: `Exception in thread "main" java.lang.ClassNotFoundException`
- **Solution**: Ensure classpath (-cp) includes the correct path to compiled classes

**Issue**: `error: class XXX is public, should be declared in a file named XXX.java`
- **Solution**: Each public class must be in its own file with matching name
