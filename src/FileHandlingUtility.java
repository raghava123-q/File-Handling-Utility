
/**
 * ============================================================================
 *  FILE HANDLING UTILITY IN JAVA
 * ============================================================================
 *  Project      : File Handling Utility
 *  Author       : CTIS9780
 *  Company      : CodTech IT Solutions
 *  Internship   : Java Programming Internship — Task-1
 *  Date         : May 2026
 *
 *  Description  : A menu-driven console application demonstrating core file
 *                 handling operations: create, read, write, append, and modify.
 *
 *  Technologies : Core Java (FileReader, BufferedReader, FileWriter,
 *                 BufferedWriter, Scanner)
 * ============================================================================
 */

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingUtility {

    // Default directory where all created files will be stored
    private static final String OUTPUT_DIR = "output";
    private static final String SEP = "════════════════════════════════════════════════════════";
    private static final String THIN = "────────────────────────────────────────────────────────";

    // Scanner object shared across all methods for user input
    private static final Scanner scanner = new Scanner(System.in);

    // ═══════════════════════════════════════════════════════════════════
    // MAIN METHOD — Entry point
    // ═══════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        // Ensure the output directory exists
        initOutputDir();
        displayBanner();

        int choice;
        do {
            displayMenu();
            choice = getIntInput("   > Enter your choice (1-6): ");

            switch (choice) {
                case 1:
                    createNewFile();
                    break;
                case 2:
                    writeToFile();
                    break;
                case 3:
                    readFromFile();
                    break;
                case 4:
                    appendToFile();
                    break;
                case 5:
                    modifyContent();
                    break;
                case 6:
                    System.out.println("\n   " + SEP);
                    System.out.println("   Thank you for using File Handling Utility!");
                    System.out.println("   Developed for CodTech IT Solutions Internship");
                    System.out.println("   " + SEP + "\n");
                    break;
                default:
                    System.out.println("\n   Invalid choice! Select 1-6.\n");
            }
        } while (choice != 6);

        scanner.close();
    }

    // ═══════════════════════════════════════════════════════════════════
    // INITIALIZE OUTPUT DIRECTORY
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Creates the output directory if it does not already exist.
     * mkdirs() creates the directory and any missing parent directories.
     */
    private static void initOutputDir() {
        File dir = new File(OUTPUT_DIR);
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("   Output directory created: " + dir.getAbsolutePath());
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    // 1. CREATE A NEW TEXT FILE
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Creates a new empty text file in the output directory.
     * Uses File.createNewFile() which returns true if created,
     * false if it already exists.
     */
    private static void createNewFile() {
        System.out.println("\n   " + THIN);
        System.out.println("   CREATE A NEW TEXT FILE");
        System.out.println("   " + THIN);

        String fileName = getStringInput("   > Enter file name (e.g., myfile): ");
        if (!fileName.endsWith(".txt"))
            fileName += ".txt";

        File newFile = new File(OUTPUT_DIR + File.separator + fileName);

        try {
            if (newFile.exists()) {
                System.out.println("\n   File '" + fileName + "' already exists!");
                System.out.println("   Location: " + newFile.getAbsolutePath());
            } else {
                if (newFile.createNewFile()) {
                    System.out.println("\n   File '" + fileName + "' created successfully!");
                    System.out.println("   Location: " + newFile.getAbsolutePath());
                } else {
                    System.out.println("\n   Failed to create the file.");
                }
            }
        } catch (IOException e) {
            System.out.println("\n   Error creating file: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // 2. WRITE DATA TO A FILE (Overwrites existing content)
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Writes user-provided text to a file, OVERWRITING existing content.
     *
     * Key: FileWriter(path, false) opens in WRITE mode (overwrites).
     * BufferedWriter wraps FileWriter for efficient buffered I/O.
     */
    private static void writeToFile() {
        System.out.println("\n   " + THIN);
        System.out.println("   WRITE DATA TO FILE");
        System.out.println("   " + THIN);

        String path = getExistingFilePath("   > Enter file name to write to: ");
        if (path == null)
            return;

        System.out.println("\n   WARNING: This will overwrite existing content!");
        String confirm = getStringInput("   > Continue? (yes/no): ");
        if (!confirm.equalsIgnoreCase("yes") && !confirm.equalsIgnoreCase("y")) {
            System.out.println("   Write operation cancelled.\n");
            return;
        }

        String content = readMultiLineInput();

        // try-with-resources ensures writer is closed automatically
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, false))) {
            // FileWriter(path, false) = WRITE mode (overwrites file)
            writer.write(content);
            writer.flush();
            System.out.println("\n   Content written to file successfully!");
        } catch (IOException e) {
            System.out.println("\n   Error writing to file: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // 3. READ AND DISPLAY FILE CONTENTS
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Reads file contents using BufferedReader wrapping FileReader.
     * BufferedReader.readLine() reads one line at a time, returning
     * null at end-of-file.
     */
    private static void readFromFile() {
        System.out.println("\n   " + THIN);
        System.out.println("   READ AND DISPLAY FILE CONTENTS");
        System.out.println("   " + THIN);

        String path = getExistingFilePath("   > Enter file name to read: ");
        if (path == null)
            return;

        System.out.println("\n   " + THIN);
        System.out.println("   FILE CONTENTS:");
        System.out.println("   " + THIN);

        int lineNum = 0;
        boolean empty = true;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            // readLine() returns null when end-of-file is reached
            while ((line = reader.readLine()) != null) {
                lineNum++;
                empty = false;
                System.out.printf("   %3d | %s%n", lineNum, line);
            }
            if (empty)
                System.out.println("   (File is empty)");
            System.out.println("   " + THIN);
            System.out.println("   Total lines: " + lineNum);
        } catch (IOException e) {
            System.out.println("\n   Error reading file: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // 4. APPEND CONTENT TO A FILE
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Appends new content AFTER existing content.
     *
     * KEY DIFFERENCE from write:
     * Write: FileWriter(path, false) -> replaces everything
     * Append: FileWriter(path, true) -> adds to the end
     */
    private static void appendToFile() {
        System.out.println("\n   " + THIN);
        System.out.println("   APPEND CONTENT TO FILE");
        System.out.println("   " + THIN);

        String path = getExistingFilePath("   > Enter file name to append to: ");
        if (path == null)
            return;

        String content = readMultiLineInput();

        // FileWriter(path, true) = APPEND mode
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, true))) {
            writer.write(content);
            writer.flush();
            System.out.println("\n   Content appended successfully!");
        } catch (IOException e) {
            System.out.println("\n   Error appending to file: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // 5. MODIFY FILE CONTENT (Find & Replace)
    // ═══════════════════════════════════════════════════════════════════
    /**
     * Modifies content by finding a search term and replacing it.
     * Steps: read entire file -> String.replace() -> write back.
     */
    private static void modifyContent() {
        System.out.println("\n   " + THIN);
        System.out.println("   MODIFY FILE CONTENT (Find & Replace)");
        System.out.println("   " + THIN);

        String path = getExistingFilePath("   > Enter file name to modify: ");
        if (path == null)
            return;

        // Step 1: Read entire file
        StringBuilder fileContent = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = reader.readLine()) != null) {
                if (!first)
                    fileContent.append(System.lineSeparator());
                fileContent.append(line);
                first = false;
            }
        } catch (IOException e) {
            System.out.println("\n   Error reading file: " + e.getMessage());
            return;
        }

        if (fileContent.length() == 0) {
            System.out.println("\n   File is empty. Nothing to modify.\n");
            return;
        }

        // Display current contents
        System.out.println("\n   Current file contents:");
        System.out.println("   " + THIN);
        String[] lines = fileContent.toString().split(System.lineSeparator());
        for (int i = 0; i < lines.length; i++) {
            System.out.printf("   %3d | %s%n", (i + 1), lines[i]);
        }
        System.out.println("   " + THIN);

        // Step 2: Get search and replacement text
        String search = getStringInput("\n   > Enter text to FIND: ");
        String replace = getStringInput("   > Enter REPLACEMENT text: ");

        String original = fileContent.toString();
        if (!original.contains(search)) {
            System.out.println("\n   Text '" + search + "' not found in file.\n");
            return;
        }

        // Step 3: Replace and count occurrences
        String modified = original.replace(search, replace);
        int count = countOccurrences(original, search);

        // Step 4: Write modified content back
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, false))) {
            writer.write(modified);
            writer.flush();
            System.out.println("\n   Modification successful!");
            System.out.println("   Replacements made: " + count);

            System.out.println("\n   Modified file contents:");
            System.out.println("   " + THIN);
            String[] modLines = modified.split(System.lineSeparator());
            for (int i = 0; i < modLines.length; i++) {
                System.out.printf("   %3d | %s%n", (i + 1), modLines[i]);
            }
            System.out.println("   " + THIN);
        } catch (IOException e) {
            System.out.println("\n   Error modifying file: " + e.getMessage());
        }
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════
    // HELPER: Count occurrences of substring
    // ═══════════════════════════════════════════════════════════════════
    private static int countOccurrences(String text, String target) {
        int count = 0, idx = 0;
        while ((idx = text.indexOf(target, idx)) != -1) {
            count++;
            idx += target.length();
        }
        return count;
    }

    // ═══════════════════════════════════════════════════════════════════
    // HELPER: Read multi-line input until "DONE"
    // ═══════════════════════════════════════════════════════════════════
    private static String readMultiLineInput() {
        System.out.println("\n   Enter text (type 'DONE' on a new line to finish):");
        System.out.println("   " + THIN);
        StringBuilder content = new StringBuilder();
        String line;
        while (true) {
            System.out.print("   ");
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("DONE"))
                break;
            content.append(line).append(System.lineSeparator());
        }
        return content.toString();
    }

    // ═══════════════════════════════════════════════════════════════════
    // HELPER: Validate file exists in output directory
    // ═══════════════════════════════════════════════════════════════════
    private static String getExistingFilePath(String prompt) {
        String name = getStringInput(prompt);
        if (!name.endsWith(".txt"))
            name += ".txt";
        String path = OUTPUT_DIR + File.separator + name;
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("\n   File '" + name + "' does not exist.");
            System.out.println("   Tip: Use option 1 to create a file first.\n");
            return null;
        }
        return path;
    }

    // ═══════════════════════════════════════════════════════════════════
    // HELPER: Validated integer input
    // ═══════════════════════════════════════════════════════════════════
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine(); // consume newline
                return val;
            } else {
                System.out.println("   Please enter a valid number!\n");
                scanner.nextLine(); // discard invalid input
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    // HELPER: Validated non-empty string input
    // ═══════════════════════════════════════════════════════════════════
    private static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty())
                return input;
            System.out.println("   Input cannot be empty!\n");
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    // UI: Welcome Banner
    // ═══════════════════════════════════════════════════════════════════
    private static void displayBanner() {
        System.out.println("\n   " + SEP);
        System.out.println("   |                                                    |");
        System.out.println("   |      FILE HANDLING UTILITY IN JAVA                 |");
        System.out.println("   |                                                    |");
        System.out.println("   |   Internship Task-1 | CodTech IT Solutions         |");
        System.out.println("   |   Developed by: 23VV1A1221                         |");
        System.out.println("   |                                                    |");
        System.out.println("   " + SEP + "\n");
    }

    // ═══════════════════════════════════════════════════════════════════
    // UI: Main Menu
    // ═══════════════════════════════════════════════════════════════════
    private static void displayMenu() {
        System.out.println("   +------------------------------------------------------+");
        System.out.println("   |                    MAIN MENU                          |");
        System.out.println("   +------------------------------------------------------+");
        System.out.println("   |   [1]  Create a New Text File                        |");
        System.out.println("   |   [2]  Write Data to File                            |");
        System.out.println("   |   [3]  Read & Display File Contents                  |");
        System.out.println("   |   [4]  Append Content to File                        |");
        System.out.println("   |   [5]  Modify File Content (Find & Replace)          |");
        System.out.println("   |   [6]  Exit Application                              |");
        System.out.println("   +------------------------------------------------------+\n");
    }
}
