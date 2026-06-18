# 📋 CodTech IT Solutions — Internship Task Report

---

## Task Details

| Field | Details |
|-------|---------|
| **Task ID** | Task-1 |
| **Task Title** | File Handling Utility in Java |
| **Intern ID** | 23VV1A1221 |
| **Domain** | Java Programming |
| **Company** | CodTech IT Solutions Pvt. Ltd. |
| **Submission Date** | May 2026 |

---

## 1. Project Description

The **File Handling Utility** is a menu-driven console application developed in **Core Java** that demonstrates essential file handling operations. The project showcases the ability to create, read, write, append, and modify text files using Java's I/O classes.

This application is designed as a practical demonstration of Java file handling concepts, featuring proper exception handling, input validation, modular code structure, and a user-friendly console interface.

---

## 2. Objective

To develop a Java program that demonstrates mastery of file handling operations including:
- Reading text files using `FileReader` and `BufferedReader`
- Writing text files using `FileWriter` and `BufferedWriter`
- Modifying text files using read-modify-write pattern
- Handling user input with `Scanner` class
- Managing exceptions with `try-catch` blocks

---

## 3. Technologies & Tools

| Category | Technology |
|----------|-----------|
| Language | Java SE (JDK 8+) |
| I/O Classes | FileReader, BufferedReader, FileWriter, BufferedWriter |
| Input | Scanner (java.util.Scanner) |
| File System | File (java.io.File) |
| IDE | VS Code / IntelliJ IDEA |

---

## 4. Features Implemented

### 4.1 Create a New Text File
- User provides a file name
- `.txt` extension auto-appended if missing
- Duplicate file detection
- Files stored in organized `output/` directory

### 4.2 Write Data to File
- Multi-line input support (terminated by "DONE")
- Overwrite confirmation prompt to prevent data loss
- Uses `BufferedWriter` for efficient writing
- `FileWriter(path, false)` for overwrite mode

### 4.3 Read and Display File Contents
- Line-by-line reading with `BufferedReader`
- Formatted output with line numbers
- Empty file detection
- Total line count display

### 4.4 Append Content to File
- Preserves existing content
- Uses `FileWriter(path, true)` for append mode
- Multi-line input support

### 4.5 Modify File Content
- Find-and-replace functionality
- Displays current content before modification
- Shows replacement count
- Displays modified content after changes

### 4.6 Additional Features
- **Input Validation**: All inputs validated for type and emptiness
- **Exception Handling**: All I/O operations wrapped in try-catch
- **Modular Design**: Separate methods for each operation
- **try-with-resources**: Automatic resource cleanup

---

## 5. Key Learning Outcomes

1. **Java I/O Streams**: Understanding of byte streams vs character streams, and the role of buffering in I/O efficiency.

2. **Exception Handling**: Practical application of try-catch blocks and try-with-resources for managing I/O exceptions gracefully.

3. **File Operations**: Clear understanding of the differences between write (overwrite), append, and read operations.

4. **Input Validation**: Techniques for validating user input to prevent runtime errors.

5. **Code Organization**: Writing clean, modular code with meaningful method names and appropriate comments.

---

## 6. Challenges Faced & Solutions

| Challenge | Solution |
|-----------|----------|
| Scanner consuming newline characters after `nextInt()` | Added `scanner.nextLine()` after `nextInt()` to consume leftover newline |
| Multi-line input from console | Implemented "DONE" keyword as input terminator |
| Preventing accidental overwrites | Added confirmation prompt before write operations |
| File path handling across OS | Used `File.separator` for platform-independent paths |

---

## 7. Project Structure

```
Task 1/
├── src/
│   └── FileHandlingUtility.java    # Main source code (300+ lines)
├── output/                          # Runtime directory for created files
├── docs/
│   └── DOCUMENTATION.md            # Detailed technical documentation
├── README.md                        # Project overview and instructions
└── INTERNSHIP_REPORT.md            # This report
```

---

## 8. How to Execute

```bash
# Compile
javac src/FileHandlingUtility.java

# Run
java -cp src FileHandlingUtility
```

---

## 9. Conclusion

This project successfully demonstrates the implementation of file handling operations in Java. The application provides a comprehensive, user-friendly interface for managing text files with proper error handling and input validation. The code is well-documented with comments explaining each section, making it suitable as a learning resource for Java beginners.

---

## 10. Declaration

I hereby declare that this project, **File Handling Utility in Java**, has been developed by me as part of the CodTech IT Solutions Java Programming Internship (Task-1). The code is original and has been written to demonstrate my understanding of Java file handling concepts.

**Intern ID**: 23VV1A1221
**Date**: May 2026

---

*Submitted to CodTech IT Solutions Pvt. Ltd. for internship task evaluation.*
