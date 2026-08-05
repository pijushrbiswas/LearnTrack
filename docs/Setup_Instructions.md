# LearnTrack - Setup Instructions

## JDK Setup

**Required**: Java 11+ (OpenJDK or Oracle JDK)

### macOS
```bash
brew install openjdk
java -version
javac -version
```

### Windows
1. Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
2. Set `JAVA_HOME` environment variable
3. Add `%JAVA_HOME%\bin` to PATH
4. Verify: `java -version`

### Linux (Ubuntu/Debian)
```bash
sudo apt-get install openjdk-11-jdk
java -version
javac -version
```

## Compilation

### Using IDE
1. Open project in IntelliJ/Eclipse
2. Mark `src` as Sources Root
3. Right-click Main.java → Run

### Command Line

**Linux/macOS** (bash 4+):
```bash
cd /path/to/LearnTrack
mkdir -p bin
javac -d bin src/com/airtribe/learntrack/**/*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

**Windows**:
```batch
mkdir bin
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\repository\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\constants\*.java src\com\airtribe\learntrack\enums\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\ui\*.java
java -cp bin com.airtribe.learntrack.ui.Main
```

## Verify Setup

```java
// HelloWorld.java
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

Expected output: `Hello, Java World!`

## Troubleshooting

| Issue | Solution |
|-------|----------|
| `javac: command not found` | Ensure JAVA_HOME is in PATH |
| `ClassNotFoundException` | Check classpath (-cp) points to bin/ directory |
| `error: class X should be in file X.java` | Each public class must have matching filename |
| `ModuleNotFoundError` | Ensure all .java files in packages are compiled together |
