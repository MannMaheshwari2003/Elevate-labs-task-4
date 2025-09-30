# Java File I/O – Notes App

A simple console Notes Manager demonstrating Java file read/write using `FileWriter`, `FileReader`, and `BufferedReader`.

## Requirements
- Java 8+ (JDK installed and `java`/`javac` on PATH)
- Terminal/PowerShell

## Project Structure
- `src/main/java/NotesApp.java` – main application
- `notes.txt` – data file where notes are stored

## Run
```bash
# From the project root
javac src/main/java/NotesApp.java
java -cp src/main/java NotesApp
```

## Features
- Add a note (appends to `notes.txt`)
- List all notes
- Search notes by keyword
- Delete all notes (with confirmation)
- Exit safely (uses try-with-resources and proper exception handling)

## Notes
- The app creates `notes.txt` if it does not exist.
- File operations use UTF-8 where applicable.
