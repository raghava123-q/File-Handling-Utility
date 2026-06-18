# 📂 File Handling Utility in Java

*COMPANY*: CODTECH IT SOLUTIONS

*NAME*:KOTHAPALLI RAGHAVENDRA

*INTERN ID*:CTIS9780

*DOMAIN*:JAVA PROGRAMMING

*DURATION*:8 WEEKS

*MENTOR*:NEELAM SANTOSH

> **CodTech IT Solutions — Java Programming Internship**
> **Task-1: File Handling Operations**

---

## 📌 Project Information

| Field | Details |
|-------|---------|
| **Intern ID** | CTIS9780 |
| **Company** | CodTech IT Solutions |
| **Domain** | Java Programming |
| **Task** | Task-1: File Handling Utility |
| **Duration** | June 28th 2026 |

---

## 📖 Project Overview

A **menu-driven console application** in Core Java that demonstrates fundamental file handling operations. The program allows users to create, read, write, append, and modify text files through an intuitive console interface with proper input validation and exception handling.

---

## ✨ Features

- ✅ **Create** new text files
- ✅ **Write** data to files (with overwrite protection)
- ✅ **Read** and display file contents with line numbers
- ✅ **Append** new content to existing files
- ✅ **Modify** content using find-and-replace
- ✅ Input validation for all user inputs
- ✅ Proper exception handling using `try-catch`
- ✅ Clean, modular code with meaningful method names
- ✅ Detailed comments for beginners

---

## 🛠️ Technologies Used

| Technology | Purpose |
|-----------|---------|
| **Java SE** | Core programming language |
| **FileReader** | Reading character streams from files |
| **BufferedReader** | Efficient buffered reading of text |
| **FileWriter** | Writing character streams to files |
| **BufferedWriter** | Efficient buffered writing of text |
| **Scanner** | Reading user input from console |
| **File** | File path management and existence checks |

---

## 📁 Folder Structure

```
Task 1/
├── src/
│   └── FileHandlingUtility.java    # Main source code
├── output/                          # Created at runtime (stores text files)
├── docs/
│   └── DOCUMENTATION.md            # Detailed project documentation
├── README.md                        # This file
└── INTERNSHIP_REPORT.md            # Internship submission report
```

---

## 🚀 How to Run

### Prerequisites
- **Java JDK 8+** installed
- Terminal / Command Prompt access

### Option 1: Command Line

```bash
# Navigate to project directory
cd "CodeTech Internship Tasks/Task 1"

# Compile the Java file
javac src/FileHandlingUtility.java

# Run the program
java -cp src FileHandlingUtility
```

### Option 2: VS Code

1. Open the `Task 1` folder in VS Code
2. Install the **Extension Pack for Java** if not already installed
3. Open `src/FileHandlingUtility.java`
4. Click the **Run** button (▶) in the top-right corner
5. Interact with the program in the integrated terminal

### Option 3: IntelliJ IDEA

1. Open IntelliJ IDEA → **File** → **Open** → Select `Task 1` folder
2. Right-click on `FileHandlingUtility.java` → **Run 'FileHandlingUtility.main()'**
3. Interact with the program in the Run console

---

## 📸 Sample Execution

### Creating a File
```
   > Enter your choice (1-6): 1

   ────────────────────────────────────────────────────────
   CREATE A NEW TEXT FILE
   ────────────────────────────────────────────────────────
   > Enter file name (e.g., myfile): sample

   File 'sample.txt' created successfully!
   Location: C:\...\output\sample.txt
```

### Writing to a File
```
   > Enter your choice (1-6): 2

   ────────────────────────────────────────────────────────
   WRITE DATA TO FILE
   ────────────────────────────────────────────────────────
   > Enter file name to write to: sample

   WARNING: This will overwrite existing content!
   > Continue? (yes/no): yes

   Enter text (type 'DONE' on a new line to finish):
   ────────────────────────────────────────────────────────
   Hello World!
   This is a file handling demo.
   Java makes file I/O simple.
   DONE

   Content written to file successfully!
```

### Reading a File
```
   > Enter your choice (1-6): 3

   ────────────────────────────────────────────────────────
   FILE CONTENTS:
   ────────────────────────────────────────────────────────
     1 | Hello World!
     2 | This is a file handling demo.
     3 | Java makes file I/O simple.
   ────────────────────────────────────────────────────────
   Total lines: 3
```

### Appending to a File
```
   > Enter your choice (1-6): 4

   Enter text (type 'DONE' on a new line to finish):
   ────────────────────────────────────────────────────────
   This line was appended!
   DONE

   Content appended successfully!
```

### Modifying Content
```
   > Enter your choice (1-6): 5

   Current file contents:
   ────────────────────────────────────────────────────────
     1 | Hello World!
     2 | This is a file handling demo.
     3 | Java makes file I/O simple.
     4 | This line was appended!
   ────────────────────────────────────────────────────────

   > Enter text to FIND: Hello World!
   > Enter REPLACEMENT text: Hello Java!

   Modification successful!
   Replacements made: 1
```

---

## 📝 Key Concepts Demonstrated

### File Handling in Java
Java provides the `java.io` package for file I/O operations. The key classes used are:

| Class | Role |
|-------|------|
| `File` | Represents a file/directory path, used for existence checks |
| `FileReader` | Reads characters from a file |
| `BufferedReader` | Adds buffering to FileReader for efficient line-by-line reading |
| `FileWriter` | Writes characters to a file |
| `BufferedWriter` | Adds buffering to FileWriter for efficient writing |

### Read vs Write vs Append

| Operation | FileWriter Mode | Effect |
|-----------|----------------|--------|
| **Write** | `FileWriter(path, false)` | Overwrites all existing content |
| **Append** | `FileWriter(path, true)` | Adds content after existing text |
| **Read** | N/A (uses FileReader) | Only reads, does not modify file |

### Exception Handling
All file operations are wrapped in `try-catch` blocks to handle `IOException` gracefully, preventing the program from crashing on errors like missing files or permission issues.

---

## 👤 Author

- **Student ID**: 23VV1A1221
- **Internship**: CodTech IT Solutions — Java Programming
- **Task**: Task-1 (File Handling Utility)

---

## 📜 License

This project is developed as part of the CodTech IT Solutions internship program.

## Output
<img width="1527" height="1018" alt="Image" src="https://github.com/user-attachments/assets/c17f0573-75c4-46de-9a5d-a8de9f9a827b" />
