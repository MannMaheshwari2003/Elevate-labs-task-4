import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NotesApp {
	private static final String NOTES_FILE = "notes.txt";

	public static void main(String[] args) {
		ensureNotesFileExists();
		printHeader();
		try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
			boolean running = true;
			while (running) {
				printMenu();
				String choice = scanner.nextLine().trim();
				switch (choice) {
					case "1":
						addNote(scanner);
						break;
					case "2":
						listNotes();
						break;
					case "3":
						searchNotes(scanner);
						break;
					case "4":
						clearNotes(scanner);
						break;
					case "5":
						System.out.println("Goodbye!");
						running = false;
						break;
					default:
						System.out.println("Invalid option. Please try again.\n");
				}
			}
		} catch (Exception ex) {
			System.err.println("Unexpected error: " + ex.getMessage());
		}
	}

	private static void printHeader() {
		System.out.println("==============================");
		System.out.println("  Java File I/O – Notes App");
		System.out.println("==============================\n");
	}

	private static void printMenu() {
		System.out.println("Choose an option:");
		System.out.println("1) Add note");
		System.out.println("2) List notes");
		System.out.println("3) Search notes");
		System.out.println("4) Delete all notes");
		System.out.println("5) Exit");
		System.out.print("> ");
	}

	private static void ensureNotesFileExists() {
		Path path = Paths.get(NOTES_FILE);
		if (!Files.exists(path)) {
			try {
				Files.createFile(path);
			} catch (IOException e) {
				System.err.println("Failed to create notes file: " + e.getMessage());
			}
		}
	}

	private static void addNote(Scanner scanner) {
		System.out.println("Enter your note (empty line to cancel):");
		String note = scanner.nextLine();
		if (note.isEmpty()) {
			System.out.println("Canceled.\n");
			return;
		}
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOTES_FILE, true))) {
			writer.write(note);
			writer.newLine();
			System.out.println("Saved.\n");
		} catch (IOException e) {
			System.err.println("Error writing note: " + e.getMessage());
		}
	}

	private static void listNotes() {
		List<String> notes = readAllNotes();
		if (notes.isEmpty()) {
			System.out.println("No notes found.\n");
			return;
		}
		System.out.println("Your notes:");
		for (int i = 0; i < notes.size(); i++) {
			System.out.println((i + 1) + ". " + notes.get(i));
		}
		System.out.println();
	}

	private static void searchNotes(Scanner scanner) {
		System.out.print("Keyword to search: ");
		String keyword = scanner.nextLine().trim().toLowerCase();
		if (keyword.isEmpty()) {
			System.out.println("Empty keyword.\n");
			return;
		}
		List<String> notes = readAllNotes();
		List<String> matches = new ArrayList<>();
		for (String n : notes) {
			if (n.toLowerCase().contains(keyword)) {
				matches.add(n);
			}
		}
		if (matches.isEmpty()) {
			System.out.println("No matches found.\n");
		} else {
			System.out.println("Matches:");
			for (String m : matches) {
				System.out.println("- " + m);
			}
			System.out.println();
		}
	}

	private static void clearNotes(Scanner scanner) {
		System.out.print("Type 'DELETE' to confirm deleting all notes: ");
		String confirm = scanner.nextLine().trim();
		if (!"DELETE".equals(confirm)) {
			System.out.println("Canceled.\n");
			return;
		}
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOTES_FILE, false))) {
			writer.write("");
			System.out.println("All notes deleted.\n");
		} catch (IOException e) {
			System.err.println("Error clearing notes: " + e.getMessage());
		}
	}

	private static List<String> readAllNotes() {
		List<String> notes = new ArrayList<>();
		File file = new File(NOTES_FILE);
		if (!file.exists()) {
			return notes;
		}
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				if (!line.trim().isEmpty()) {
					notes.add(line);
				}
			}
		} catch (IOException e) {
			System.err.println("Error reading notes: " + e.getMessage());
		}
		return notes;
	}
}
