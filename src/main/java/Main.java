import exception.InvalidDiscountPercentException;
import exception.InvalidRentalDaysException;
import model.RentalAgreement;
import service.RentalService;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final RentalService rentalService = new RentalService();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("M/d/yy");
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("         TOOL RENTAL POINT-OF-SALE SYSTEM");
        System.out.println("=".repeat(60));
        System.out.println();

        while (true) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. Run Demo Mode (all test scenarios)");
            System.out.println("2. Interactive Checkout");
            System.out.println("3. Quick Checkout (single entry)");
            System.out.println("4. View Available Tools");
            System.out.println("5. Exit");
            System.out.print("\nYour choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> runDemoMode();
                case "2" -> runInteractiveMode();
                case "3" -> runQuickCheckout();
                case "4" -> displayAvailableTools();
                case "5" -> {
                    System.out.println("\nThank you for using the Tool Rental System!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("\nInvalid choice. Please select 1-5.");
            }
        }
    }

    /**
     * Runs all test scenarios from the specification.
     */
    private static void runDemoMode() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMO MODE - Running All Test Scenarios");
        System.out.println("=".repeat(60));

        // Test 1 - Invalid discount
        System.out.println("\n--- Test 1: Invalid Discount Percent (Should Fail) ---");
        try {
            rentalService.checkout("JAKR", 5, 101, LocalDate.of(2015, Month.SEPTEMBER, 3));
            System.out.println("ERROR: Should have thrown exception!");
        } catch (InvalidDiscountPercentException e) {
            System.out.println("✓ Expected error: " + e.getMessage());
        }

        // Test 2
        System.out.println("\n--- Test 2: Ladder with Independence Day Weekend ---");
        processCheckout("LADW", 3, 10, LocalDate.of(2020, Month.JULY, 2));

        // Test 3
        System.out.println("\n--- Test 3: Chainsaw with Independence Day ---");
        processCheckout("CHNS", 5, 25, LocalDate.of(2015, Month.JULY, 2));

        // Test 4
        System.out.println("\n--- Test 4: Jackhammer with Labor Day ---");
        processCheckout("JAKD", 6, 0, LocalDate.of(2015, Month.SEPTEMBER, 3));

        // Test 5
        System.out.println("\n--- Test 5: Jackhammer Long Rental ---");
        processCheckout("JAKR", 9, 0, LocalDate.of(2015, Month.JULY, 2));

        // Test 6
        System.out.println("\n--- Test 6: Jackhammer with 50% Discount ---");
        processCheckout("JAKR", 4, 50, LocalDate.of(2020, Month.JULY, 2));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Demo Complete!");
        System.out.println("=".repeat(60));
    }

    private static void runInteractiveMode() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("INTERACTIVE CHECKOUT MODE");
        System.out.println("=".repeat(60));

        while (true) {
            try {
                // Display available tools
                displayAvailableTools();

                // Get tool code
                System.out.print("\nEnter tool code (or 'back' to return): ");
                String toolCode = scanner.nextLine().trim().toUpperCase();
                if (toolCode.equals("BACK")) {
                    return;
                }

                // Get rental days
                System.out.print("Enter rental days (minimum 1): ");
                int rentalDays = Integer.parseInt(scanner.nextLine().trim());

                // Get discount percent
                System.out.print("Enter discount percent (0-100): ");
                int discountPercent = Integer.parseInt(scanner.nextLine().trim());

                // Get checkout date
                System.out.print("Enter checkout date (M/d/yy, e.g., 7/2/20): ");
                String dateStr = scanner.nextLine().trim();
                LocalDate checkoutDate = LocalDate.parse(dateStr, DATE_FORMATTER);

                // Process checkout
                System.out.println("\n" + "-".repeat(60));
                processCheckout(toolCode, rentalDays, discountPercent, checkoutDate);
                System.out.println("-".repeat(60));

                // Ask if they want to continue
                System.out.print("\nProcess another rental? (yes/no): ");
                String response = scanner.nextLine().trim().toLowerCase();
                if (!response.equals("yes") && !response.equals("y")) {
                    return;
                }

            } catch (NumberFormatException e) {
                System.out.println("\n✗ Error: Please enter a valid number.");
            } catch (DateTimeParseException e) {
                System.out.println("\n✗ Error: Invalid date format. Please use M/d/yy (e.g., 7/2/20).");
            } catch (Exception e) {
                System.out.println("\n✗ Error: " + e.getMessage());
            }
        }
    }


    private static void runQuickCheckout() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("QUICK CHECKOUT");
        System.out.println("=".repeat(60));

        try {
            displayAvailableTools();

            System.out.print("\nEnter: ToolCode RentalDays DiscountPercent Date(M/d/yy)\n");
            System.out.print("Example: LADW 3 10 7/2/20\n");
            System.out.print("\nInput: ");

            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+");

            if (parts.length != 4) {
                System.out.println("\n✗ Error: Please provide all 4 values separated by spaces.");
                return;
            }

            String toolCode = parts[0].toUpperCase();
            int rentalDays = Integer.parseInt(parts[1]);
            int discountPercent = Integer.parseInt(parts[2]);
            LocalDate checkoutDate = LocalDate.parse(parts[3], DATE_FORMATTER);

            System.out.println("\n" + "-".repeat(60));
            processCheckout(toolCode, rentalDays, discountPercent, checkoutDate);
            System.out.println("-".repeat(60));

        } catch (NumberFormatException e) {
            System.out.println("\n✗ Error: Invalid number format.");
        } catch (DateTimeParseException e) {
            System.out.println("\n✗ Error: Invalid date format. Use M/d/yy (e.g., 7/2/20).");
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    /**
     * Displays all available tools.
     */
    private static void displayAvailableTools() {
        System.out.println("\nAvailable Tools:");
        System.out.println("-".repeat(60));
        System.out.printf("%-10s %-15s %-12s %s%n", "Tool Code", "Tool Type", "Brand", "Daily Charge");
        System.out.println("-".repeat(60));
        System.out.printf("%-10s %-15s %-12s %s%n", "CHNS", "Chainsaw", "Stihl", "$1.49");
        System.out.printf("%-10s %-15s %-12s %s%n", "LADW", "Ladder", "Werner", "$1.99");
        System.out.printf("%-10s %-15s %-12s %s%n", "JAKD", "Jackhammer", "DeWalt", "$2.99");
        System.out.printf("%-10s %-15s %-12s %s%n", "JAKR", "Jackhammer", "Ridgid", "$2.99");
        System.out.println("-".repeat(60));
    }

    /**
     * Processes a checkout and prints the rental agreement.
     */
    private static void processCheckout(String toolCode, int rentalDays, int discountPercent, LocalDate checkoutDate) {
        try {
            RentalAgreement agreement = rentalService.checkout(toolCode, rentalDays, discountPercent, checkoutDate);
            System.out.println();
            agreement.print();
            System.out.println();
        } catch (InvalidRentalDaysException | InvalidDiscountPercentException | IllegalArgumentException e) {
            System.out.println("\n✗ Checkout Failed: " + e.getMessage() + "\n");
        }
    }
}
