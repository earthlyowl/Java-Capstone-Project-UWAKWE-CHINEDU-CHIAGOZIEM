import java.util.Scanner;

/**
 * JAVA CALCULATOR - Interactive Console Application
 * 
 * This program provides a user-friendly calculator that supports basic arithmetic operations.
 * Features a continuous menu system allowing multiple calculations without restarting.
 * 
 * Features:
 * - Addition, Subtraction, Multiplication, Division
 * - Input validation and error handling
 * - Continuous operation mode with loop
 * - Division by zero protection
 * 
 * @author Student
 * @version 1.0
 */

public class Calculator {
    
    // Scanner object for reading user input
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Main method - Entry point of the calculator application
     * Displays menu and handles user choices
     */
    public static void main(String[] args) {
        displayWelcomeMessage();
        
        boolean continueProgram = true;
        
        // Main loop - allows continuous calculations
        while (continueProgram) {
            displayMenu();
            
            try {
                int choice = getUserChoice();
                
                if (choice == 5) {
                    // Exit option
                    continueProgram = false;
                    displayExitMessage();
                } else if (choice >= 1 && choice <= 4) {
                    // Perform calculation based on user choice
                    performCalculation(choice);
                } else {
                    // Invalid menu choice
                    System.out.println("❌ Invalid choice! Please select an option between 1 and 5.\n");
                }
            } catch (Exception e) {
                // Handle any unexpected errors
                System.out.println("❌ An error occurred. Please try again.\n");
                scanner.nextLine(); // Clear the input buffer
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays a welcome message at program startup
     */
    private static void displayWelcomeMessage() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      WELCOME TO JAVA CALCULATOR       ║");
        System.out.println("║   Perform Arithmetic Operations      ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMenu() {
        System.out.println("┌────────────────────────────────────────┐");
        System.out.println("│          CALCULATOR MENU              │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.println("│  1. Addition (+)                       │");
        System.out.println("│  2. Subtraction (-)                    │");
        System.out.println("│  3. Multiplication (*)                 │");
        System.out.println("│  4. Division (/)                       │");
        System.out.println("│  5. Exit                               │");
        System.out.println("└────────────────────────────────────────┘");
    }
    
    /**
     * Gets the user's menu choice with validation
     * 
     * @return the user's choice as an integer
     */
    private static int getUserChoice() {
        System.out.print("Enter your choice (1-5): ");
        
        try {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input! Please enter a number.\n");
                scanner.nextLine(); // Clear the input buffer
                return -1; // Return invalid choice
            }
        } catch (Exception e) {
            System.out.println("❌ An error occurred while reading input.\n");
            scanner.nextLine();
            return -1;
        }
    }
    
    /**
     * Gets two numbers from the user with validation
     * Handles non-numeric input gracefully
     * 
     * @return an array of two double values [num1, num2]
     */
    private static double[] getOperands() {
        double[] operands = new double[2];
        
        try {
            System.out.print("Enter first number: ");
            if (scanner.hasNextDouble()) {
                operands[0] = scanner.nextDouble();
            } else {
                System.out.println("❌ Invalid input! Please enter a valid number.\n");
                scanner.nextLine();
                return null;
            }
            
            System.out.print("Enter second number: ");
            if (scanner.hasNextDouble()) {
                operands[1] = scanner.nextDouble();
            } else {
                System.out.println("❌ Invalid input! Please enter a valid number.\n");
                scanner.nextLine();
                return null;
            }
            
            scanner.nextLine(); // Clear the newline from input buffer
            return operands;
        } catch (Exception e) {
            System.out.println("❌ An error occurred while reading input.\n");
            scanner.nextLine();
            return null;
        }
    }
    
    /**
     * Performs the selected arithmetic operation
     * 
     * @param choice the operation selected (1=add, 2=subtract, 3=multiply, 4=divide)
     */
    private static void performCalculation(int choice) {
        double[] operands = getOperands();
        
        // Check if operands were obtained successfully
        if (operands == null) {
            return;
        }
        
        double num1 = operands[0];
        double num2 = operands[1];
        double result = 0;
        String operation = "";
        
        // Execute appropriate operation based on choice
        switch (choice) {
            case 1:
                // Addition
                result = add(num1, num2);
                operation = "Addition";
                break;
            case 2:
                // Subtraction
                result = subtract(num1, num2);
                operation = "Subtraction";
                break;
            case 3:
                // Multiplication
                result = multiply(num1, num2);
                operation = "Multiplication";
                break;
            case 4:
                // Division (with zero check)
                if (num2 == 0) {
                    System.out.println("❌ Error: Division by zero is not allowed!\n");
                    return;
                }
                result = divide(num1, num2);
                operation = "Division";
                break;
        }
        
        // Display the result
        displayResult(num1, num2, result, operation);
    }
    
    /**
     * Adds two numbers
     * 
     * @param num1 the first number
     * @param num2 the second number
     * @return the sum of num1 and num2
     */
    private static double add(double num1, double num2) {
        return num1 + num2;
    }
    
    /**
     * Subtracts two numbers
     * 
     * @param num1 the first number
     * @param num2 the number to subtract
     * @return the difference (num1 - num2)
     */
    private static double subtract(double num1, double num2) {
        return num1 - num2;
    }
    
    /**
     * Multiplies two numbers
     * 
     * @param num1 the first number
     * @param num2 the second number
     * @return the product of num1 and num2
     */
    private static double multiply(double num1, double num2) {
        return num1 * num2;
    }
    
    /**
     * Divides two numbers
     * Note: Caller must check that num2 != 0
     * 
     * @param num1 the dividend
     * @param num2 the divisor
     * @return the quotient (num1 / num2)
     */
    private static double divide(double num1, double num2) {
        return num1 / num2;
    }
    
    /**
     * Displays the calculation result in a formatted way
     * 
     * @param num1 the first operand
     * @param num2 the second operand
     * @param result the result of the operation
     * @param operation the name of the operation performed
     */
    private static void displayResult(double num1, double num2, double result, String operation) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         CALCULATION RESULT            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.printf("║ Operation: %-27s ║%n", operation);
        System.out.printf("║ Number 1:  %-27.2f ║%n", num1);
        System.out.printf("║ Number 2:  %-27.2f ║%n", num2);
        System.out.println("├════════════════════════════════════════┤");
        System.out.printf("║ Result:    %-27.2f ║%n", result);
        System.out.println("╚════════════════════════════════════════╝\n");
    }
    
    /**
     * Displays a farewell message when the user exits
     */
    private static void displayExitMessage() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  Thank you for using Java Calculator! ║");
        System.out.println("║          Program Terminated           ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
}
