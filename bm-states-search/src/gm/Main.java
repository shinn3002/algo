package gm;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI for the assignment:
 * 1) Display the text
 * 2) Search (Boyer–Moore bad character rule)
 * 3) Exit program
 *
 * Case-sensitive search by design (documented in README).
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main (String[] args) {
        while (true) {
            printMenu();
            String input = SCANNER.nextLine().trim();
            switch (input) {
                case "1":
                    handleDisplay();
                    break;
                case "2":
                    handleSearch();
                    break;
                case "3":
                    System.out.println("Exiting program. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid selection. Please enter 1, 2, or 3.");
            }
            System.out.println();
        }
    }

    private static void printMenu () {
        System.out.println("===== U.S. States Search (Boyer–Moore: Bad Character Rule) =====");
        System.out.println("1) Display the text");
        System.out.println("2) Search");
        System.out.println("3) Exit program");
        System.out.print("Select an option (1-3): ");
    }

    private static void handleDisplay () {
        String text = States.getText();
        System.out.println();
        System.out.println("--- Text (50 U.S. States, comma-separated) ---");
        System.out.println(text);
    }

    private static void handleSearch () {
        System.out.print("Enter a pattern to search (case-sensitive): ");
        String pattern = SCANNER.nextLine();
        if (pattern == null || pattern.trim().isEmpty()) {
            System.out.println("Pattern must be non-empty. Please try again.");
            return;
        }
        String text = States.getText();
        List<Integer> indices = BoyerMoore.search(text, pattern);
        if (indices.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("Matches at indices: " + indices);
        }
    }
}
