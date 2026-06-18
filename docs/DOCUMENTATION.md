# 📘 File Handling Utility — Technical Documentation

> CodTech IT Solutions | Java Programming Internship | Task-1

---

## Table of Contents

1. [Introduction](#1-introduction)
2. [Objectives](#2-objectives)
3. [File Handling in Java — Theory](#3-file-handling-in-java--theory)
4. [Program Architecture](#4-program-architecture)
5. [Method-by-Method Explanation](#5-method-by-method-explanation)
6. [Exception Handling Strategy](#6-exception-handling-strategy)
7. [Read vs Write vs Append — Explained](#7-read-vs-write-vs-append--explained)
8. [Program Flow](#8-program-flow)
9. [Sample Input & Output](#9-sample-input--output)
10. [Execution Instructions](#10-execution-instructions)

---

## 1. Introduction

This document provides a detailed technical explanation of the **File Handling Utility** project developed as Task-1 of the CodTech IT Solutions Java Programming Internship.

The application is a **menu-driven console program** that demonstrates the five fundamental file operations in Java:
- Creating files
- Writing data to files
- Reading data from files
- Appending data to files
- Modifying (find and replace) file content

---

## 2. Objectives

1. Demonstrate proficiency in Java file I/O operations
2. Use `FileReader`, `BufferedReader`, `FileWriter`, `BufferedWriter`, and `Scanner`
3. Implement proper exception handling with `try-catch`
4. Create a user-friendly, menu-driven console interface
5. Write clean, modular, and well-documented code

---

## 3. File Handling in Java — Theory

### What is File Handling?
File handling refers to the ability to read from and write to files on the file system. Java provides the `java.io` package with classes for handling files.

### Core Classes Used

#### `File` Class
```java
File file = new File("output/sample.txt");
```
- Represents a file or directory path
- Does NOT actually open or modify the file
- Used for: checking existence (`exists()`), creating files (`createNewFile()`), creating directories (`mkdirs()`)

#### `FileReader` Class
```java
FileReader fr = new FileReader("output/sample.txt");
```
- Opens a file for reading character data
- Reads characters one at a time (inefficient alone)
- Should be wrapped in BufferedReader for efficiency

#### `BufferedReader` Class
```java
BufferedReader br = new BufferedReader(new FileReader("file.txt"));
String line = br.readLine();
```
- Wraps FileReader to add an internal buffer
- Reads large chunks of data at once into memory
- Provides `readLine()` method for convenient line-by-line reading
- Much faster than reading character by character

#### `FileWriter` Class
```java
FileWriter fw = new FileWriter("file.txt", true);  // true = append mode
```
- Opens a file for writing character data
- Constructor takes a boolean parameter:
  - `false` = write mode (overwrites existing content)
  - `true` = append mode (adds after existing content)

#### `BufferedWriter` Class
```java
BufferedWriter bw = new BufferedWriter(new FileWriter("file.txt"));
bw.write("Hello");
bw.flush();
```
- Wraps FileWriter to add buffering
- Collects characters in memory, writes in bulk
- `flush()` forces all buffered data to be written
- Much more efficient than writing character by character

#### `Scanner` Class
```java
Scanner sc = new Scanner(System.in);
String input = sc.nextLine();
```
- Reads user input from the console (System.in)
- Provides methods like `nextLine()`, `nextInt()`, `hasNextInt()`

---

## 4. Program Architecture

### Class Structure
The program is a single-class application (`FileHandlingUtility`) with static methods:

```
FileHandlingUtility
├── main()              → Entry point, menu loop
├── initOutputDir()     → Creates output directory
├── createNewFile()     → Menu option 1
├── writeToFile()       → Menu option 2
├── readFromFile()      → Menu option 3
├── appendToFile()      → Menu option 4
├── modifyContent()     → Menu option 5
├── readMultiLineInput()→ Helper: multi-line input
├── getExistingFilePath()→ Helper: file validation
├── getIntInput()       → Helper: integer validation
├── getStringInput()    → Helper: string validation
├── countOccurrences()  → Helper: substring counting
├── displayBanner()     → UI: welcome screen
└── displayMenu()       → UI: main menu
```

### Design Decisions
1. **Single-class design**: Keeps the project simple for beginners
2. **Static methods**: No object instantiation needed for utility operations
3. **Output directory**: All files stored in `output/` to keep project organized
4. **Input validation**: Every input is validated before processing
5. **try-with-resources**: Ensures streams are always closed properly

---

## 5. Method-by-Method Explanation

### `main(String[] args)`
- Initializes the output directory
- Displays the welcome banner
- Enters a `do-while` loop that:
  1. Shows the menu
  2. Reads user choice
  3. Routes to the appropriate method via `switch-case`
  4. Repeats until choice is 6 (exit)

### `createNewFile()`
1. Prompts for file name
2. Auto-appends `.txt` if not present
3. Checks if file already exists using `File.exists()`
4. Creates file using `File.createNewFile()`
5. Displays success/error message

### `writeToFile()`
1. Gets and validates the file path
2. Warns user about overwriting
3. Reads multi-line input (until "DONE")
4. Opens file with `FileWriter(path, false)` — **write mode**
5. Writes content via `BufferedWriter`

### `readFromFile()`
1. Gets and validates the file path
2. Opens file with `BufferedReader(new FileReader(path))`
3. Reads line by line with `readLine()`
4. Displays each line with line number
5. Shows total line count

### `appendToFile()`
1. Gets and validates the file path
2. Reads multi-line input
3. Opens file with `FileWriter(path, true)` — **append mode**
4. Writes content via `BufferedWriter`

### `modifyContent()`
1. Reads entire file into a `StringBuilder`
2. Displays current contents
3. Gets search term and replacement text
4. Checks if search term exists with `String.contains()`
5. Replaces all occurrences with `String.replace()`
6. Counts occurrences for user feedback
7. Writes modified content back to file

---

## 6. Exception Handling Strategy

All file operations use **try-with-resources** syntax:

```java
try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
    writer.write(content);
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
```

**Benefits:**
- Resources (streams) are automatically closed even if exceptions occur
- Prevents resource leaks (open file handles)
- `IOException` is caught and displayed with a user-friendly message
- The program continues running after an error (doesn't crash)

**Common exceptions handled:**
| Exception | When It Occurs |
|-----------|---------------|
| `FileNotFoundException` | File doesn't exist when trying to read |
| `IOException` | General I/O error (permissions, disk full, etc.) |
| `InputMismatchException` | User enters text when number expected |

---

## 7. Read vs Write vs Append — Explained

### Read Operation
- **Purpose**: View file contents without changing them
- **Classes**: `FileReader` + `BufferedReader`
- **Effect**: File is opened in read-only mode
- **Data flow**: File → FileReader → BufferedReader → Program → Console

### Write Operation
- **Purpose**: Store new data in a file
- **Classes**: `FileWriter(path, false)` + `BufferedWriter`
- **Effect**: **ALL existing content is DELETED** and replaced
- **Data flow**: Console → Program → BufferedWriter → FileWriter → File

### Append Operation
- **Purpose**: Add new data to the end of existing content
- **Classes**: `FileWriter(path, true)` + `BufferedWriter`
- **Effect**: Existing content is **PRESERVED**, new data added at end
- **Data flow**: Same as write, but content is added after existing text

### Key Code Difference
```java
// WRITE (overwrites):
new FileWriter("file.txt", false)

// APPEND (preserves):
new FileWriter("file.txt", true)
```
The only difference is the second boolean parameter in `FileWriter`.

---

## 8. Program Flow

```
Start
  │
  ├─► Initialize output directory
  ├─► Display welcome banner
  │
  ├─► LOOP START
  │     │
  │     ├─► Display menu
  │     ├─► Read user choice
  │     │
  │     ├─► Choice 1: Create File
  │     │     ├─► Get file name
  │     │     ├─► Check if exists
  │     │     └─► Create with File.createNewFile()
  │     │
  │     ├─► Choice 2: Write to File
  │     │     ├─► Validate file exists
  │     │     ├─► Confirm overwrite
  │     │     ├─► Read multi-line input
  │     │     └─► Write with BufferedWriter (overwrite mode)
  │     │
  │     ├─► Choice 3: Read File
  │     │     ├─► Validate file exists
  │     │     ├─► Read with BufferedReader
  │     │     └─► Display with line numbers
  │     │
  │     ├─► Choice 4: Append to File
  │     │     ├─► Validate file exists
  │     │     ├─► Read multi-line input
  │     │     └─► Write with BufferedWriter (append mode)
  │     │
  │     ├─► Choice 5: Modify Content
  │     │     ├─► Read entire file
  │     │     ├─► Display current content
  │     │     ├─► Get search & replace terms
  │     │     ├─► String.replace()
  │     │     └─► Write modified content back
  │     │
  │     └─► Choice 6: Exit
  │
  └─► LOOP END (when choice == 6)
        │
        └─► Close Scanner → END
```

---

## 9. Sample Input & Output

### Complete Sample Session

**Input sequence:**
1. Create file "demo"
2. Write "Hello World\nJava Programming\nFile Handling" to it
3. Read the file
4. Append "New line added"
5. Modify "Hello World" → "Hello Java"
6. Read again to verify
7. Exit

**Expected output:** See README.md for detailed console output.

---

## 10. Execution Instructions

### Using Command Line (Windows)
```cmd
cd "CodeTech Internship Tasks\Task 1"
javac src\FileHandlingUtility.java
java -cp src FileHandlingUtility
```

### Using Command Line (Linux/Mac)
```bash
cd "CodeTech Internship Tasks/Task 1"
javac src/FileHandlingUtility.java
java -cp src FileHandlingUtility
```

### Using VS Code
1. Install **Extension Pack for Java**
2. Open folder → `Task 1`
3. Open `src/FileHandlingUtility.java`
4. Click ▶ Run button (top-right)
5. Use the integrated terminal for input

### Using IntelliJ IDEA
1. File → Open → Select `Task 1` folder
2. Mark `src` as Sources Root (right-click → Mark Directory As → Sources Root)
3. Right-click `FileHandlingUtility.java` → Run
4. Use the Run console for input

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| `javac` not found | Add Java JDK `bin` folder to system PATH |
| File permission error | Run terminal as Administrator |
| `output` directory missing | The program creates it automatically |

---

*Document prepared for CodTech IT Solutions Internship — Task-1 Evaluation*
