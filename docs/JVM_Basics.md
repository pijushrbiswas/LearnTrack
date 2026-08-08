# JVM Basics

## JVM, JRE, JDK Hierarchy

```
┌─────────────────────────────────────────────────────┐
│ JDK (Java Development Kit)                          │
│ ┌───────────────────────────────────────────────┐   │
│ │ JRE (Java Runtime Environment)                │   │
│ │ ┌────────────────────────────────────────┐    │   │
│ │ │ JVM (Java Virtual Machine)             │    │   │
│ │ │ - Class loader                         │    │   │
│ │ │ - Bytecode verifier                    │    │   │
│ │ │ - Execution engine (interpreter/JIT)   │    │   │
│ │ └────────────────────────────────────────┘    │   │
│ │ - Core libraries (java.lang, java.util, etc) │   │
│ │ - Other runtime files                        │   │
│ └───────────────────────────────────────────────┘   │
│ - javac compiler                                    │
│ - Debugger & development tools                      │
│ - Documentation                                     │
└─────────────────────────────────────────────────────┘
```

**JVM**: Abstract machine that executes bytecode (platform-independent)
**JRE**: Runtime environment (JVM + libraries) for running Java programs
**JDK**: Development kit for developers (JRE + compiler + tools)

## Compilation Pipeline

```
Source (.java)
    ↓
[javac - Java Compiler]
    ↓
Bytecode (.class)
    ↓
[JVM]
    ├─→ Class Loading
    ├─→ Bytecode Verification
    ├─→ JIT Compilation (bytecode → native machine code)
    ↓
Native Execution
```

## Bytecode

- Intermediate representation between source and machine code
- Platform-independent (same .class runs on any JVM)
- Executed by JIT compiler at runtime, not interpreted line-by-line
- Example: `Student.java` → `Student.class` (bytecode)

## Write Once, Run Anywhere (WORA)

The same compiled bytecode (.class file) runs on any platform with a JVM:

```
Student.class (created on macOS)
    ↓ can run on
    ├─ Windows JVM (same bytecode, no recompilation)
    ├─ Linux JVM (same bytecode, no recompilation)
    ├─ macOS JVM (same bytecode, no recompilation)
    └─ Android JVM (same bytecode, no recompilation)
```

This is Java's key advantage—platform independence achieved through bytecode abstraction.

## JVM Execution Steps

1. **Class Loading**: Load .class files into memory
2. **Bytecode Verification**: Validate bytecode safety and correctness
3. **Execution**: Execute via interpreter or JIT compiler
4. **Memory Management**: Automatic garbage collection (unlike C/C++)

## Key Differences

| JDK | JRE | JVM |
|-----|-----|-----|
| Development tool | Runtime only | Execution engine |
| Includes compiler | No compiler | Interprets/compiles bytecode |
| Includes debugger | No debugger | No debugging tools |
| Needed for development | For end-users | Part of JRE |
