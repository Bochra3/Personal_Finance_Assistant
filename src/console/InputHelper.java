
package console;

import java.math.BigDecimal;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputHelper {

    private final Scanner scanner;

    // Constructor
    public InputHelper(Scanner scanner) {

        if (scanner == null) {
            throw new IllegalArgumentException(
                "Scanner cannot be null"
            );
        }

        this.scanner = scanner;
    }

    // Read a non-empty string
    public String readNonEmptyString(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println(
                "Input cannot be empty. Please try again."
            );
        }
    }

    // Read and validate a monetary amount
    public BigDecimal readAmount(
            String prompt,
            boolean allowZero) {

        while (true) {

            System.out.print(prompt);

            try {

                BigDecimal amount = new BigDecimal(
                    scanner.nextLine().trim()
                );

                if (allowZero &&
                    amount.compareTo(BigDecimal.ZERO) >= 0) {

                    return amount;
                }

                if (!allowZero &&
                    amount.compareTo(BigDecimal.ZERO) > 0) {

                    return amount;
                }

                System.out.println(
                    "Please enter a valid positive amount."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid amount. Please enter a number."
                );
            }
        }
    }
    
    public int readIntInRange(String prompt, int min, int max) {
        
        while (true) {
            
            System.out.print(prompt);
            
            try {
                int choice = Integer.parseInt(
                    scanner.nextLine().trim()
                );
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println(
                    "Please enter a number between " + min + " and " + max + "."
                );
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Please enter a whole number."
                );
            }
        }
    }
    
    public String readName(String prompt) {
        
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }
            
            if (!input.matches("[\\p{L}]+([ '\\-][\\p{L}]+)*")) {
                System.out.println(
                    "Invalid name. Please use letters only."
                );
                continue;
            }
            return input;
        }
    }

    public void pressEnterToContinue() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println(
                    "Invalid date. Please use YYYY-MM-DD format."
                );
            }
        }
    }


}

