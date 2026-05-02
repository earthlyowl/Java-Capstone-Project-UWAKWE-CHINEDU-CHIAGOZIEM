import java.util.Scanner;

/**
 * UNIT CONVERTER - Interactive Console Application
 * 
 * This program provides a comprehensive unit converter with support for multiple
 * measurement systems. It offers continuous conversion operations without requiring restart.
 * 
 * Supported Conversions:
 * - Temperature: Celsius ↔ Fahrenheit
 * - Distance: Kilometers ↔ Miles
 * - Currency: Naira ↔ Dollar
 * - BONUS: Kilograms ↔ Pounds
 * - BONUS: Meters ↔ Feet
 * 
 * Features:
 * - Bidirectional conversions
 * - Input validation and error handling
 * - Continuous operation mode with loop
 * - User-friendly menu interface
 * 
 * @author Uwakwe chinedu Chiagoziem
 * @version 1.0
 */

public class UnitConverter {
    
    // Scanner object for reading user input
    private static final Scanner scanner = new Scanner(System.in);
    
    // Sentinel value for invalid numeric input
    private static final double ERROR_SENTINEL = Double.NaN;
    
    // Currency exchange rates (using realistic example rates)
    private static final double NAIRA_TO_DOLLAR = 0.00066; // 1 NGN = 0.00066 USD (approximate)
    private static final double DOLLAR_TO_NAIRA = 1512.00;  // 1 USD = 1512 NGN (approximate)
    
    /**
     * Main method - Entry point of the unit converter application
     * Displays menu and handles user choices
     */
    public static void main(String[] args) {
        displayWelcomeMessage();
        
        boolean continueProgram = true;
        
        // Main loop - allows continuous conversions
        while (continueProgram) {
            displayMainMenu();
            
            try {
                int choice = getUserChoice();
                
                if (choice == 0) {
                    // Exit option
                    continueProgram = false;
                    displayExitMessage();
                } else if (choice >= 1 && choice <= 5) {
                    // Perform conversion based on user choice
                    performConversion(choice);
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
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO UNIT CONVERTER PRO       ║");
        System.out.println("║     Convert Between Units Instantly     ║");
        System.out.println("╚═══════════════════════════════════════════╝\n");
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMainMenu() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│        MAIN CONVERSION MENU            │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. Temperature (Celsius ↔ Fahrenheit) │");
        System.out.println("│  2. Distance (Kilometers ↔ Miles)      │");
        System.out.println("│  3. Currency (Naira ↔ Dollar)          │");
        System.out.println("│  4. Weight (Kilograms ↔ Pounds)    [B] │");
        System.out.println("│  5. Length (Meters ↔ Feet)         [B] │");
        System.out.println("│  0. Exit                                │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("     [B] = Bonus Conversion\n");
    }
    
    /**
     * Gets the user's menu choice with validation
     * 
     * @return the user's choice as an integer
     */
    private static int getUserChoice() {
        System.out.print("Select a conversion (0-5): ");
        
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
     * Displays a submenu for choosing conversion direction
     * 
     * @param conversionType the type of conversion being performed
     * @return the user's direction choice (1 or 2)
     */
    private static int getConversionDirection(String conversionType) {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│      SELECT CONVERSION DIRECTION       │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. " + conversionType + " →");
        System.out.println("│  2. " + conversionType + " ←");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.print("Enter your choice (1 or 2): ");
        
        try {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("❌ Invalid input!\n");
                scanner.nextLine();
                return -1;
            }
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
    
    /**
     * Gets a numeric value from the user with validation
     * 
     * @param prompt the message to display to the user
     * @return the numeric value entered, or NaN if invalid
     */
    private static double getNumericInput(String prompt) {
        System.out.print(prompt);
        
        try {
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Clear the newline
                return value;
            } else {
                System.out.println("❌ Invalid input! Please enter a valid number.\n");
                scanner.nextLine();
                return ERROR_SENTINEL;
            }
        } catch (Exception e) {
            System.out.println("❌ An error occurred while reading input.\n");
            scanner.nextLine();
            return ERROR_SENTINEL;
        }
    }
    
    /**
     * Performs the selected conversion operation
     * 
     * @param choice the conversion type selected
     */
    private static void performConversion(int choice) {
        switch (choice) {
            case 1:
                convertTemperature();
                break;
            case 2:
                convertDistance();
                break;
            case 3:
                convertCurrency();
                break;
            case 4:
                convertWeight();
                break;
            case 5:
                convertLength();
                break;
            default:
                System.out.println("❌ Invalid selection!\n");
        }
    }
    
    /**
     * Handles temperature conversion (Celsius ↔ Fahrenheit)
     */
    private static void convertTemperature() {
        int direction = getConversionDirection("Celsius ↔ Fahrenheit");
        
        if (direction == 1) {
            // Celsius to Fahrenheit
            double celsius = getNumericInput("Enter temperature in Celsius: ");
            if (!Double.isNaN(celsius)) { // Check for valid input (not error sentinel)
                double fahrenheit = celsiusToFahrenheit(celsius);
                displayConversionResult(celsius, "°C", fahrenheit, "°F");
            }
        } else if (direction == 2) {
            // Fahrenheit to Celsius
            double fahrenheit = getNumericInput("Enter temperature in Fahrenheit: ");
            if (!Double.isNaN(fahrenheit)) { // Check for valid input (not error sentinel)
                double celsius = fahrenheitToCelsius(fahrenheit);
                displayConversionResult(fahrenheit, "°F", celsius, "°C");
            }
        } else {
            System.out.println("❌ Invalid choice!\n");
        }
    }
    
    /**
     * Converts Celsius to Fahrenheit
     * Formula: (C × 9/5) + 32 = F
     * 
     * @param celsius the temperature in Celsius
     * @return the temperature in Fahrenheit
     */
    private static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }
    
    /**
     * Converts Fahrenheit to Celsius
     * Formula: (F - 32) × 5/9 = C
     * 
     * @param fahrenheit the temperature in Fahrenheit
     * @return the temperature in Celsius
     */
    private static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
    
    /**
     * Handles distance conversion (Kilometers ↔ Miles)
     */
    private static void convertDistance() {
        int direction = getConversionDirection("Kilometers ↔ Miles");
        
        if (direction == 1) {
            // Kilometers to Miles
            double kilometers = getNumericInput("Enter distance in Kilometers: ");
            if (!Double.isNaN(kilometers)) { // Check for valid input (not error sentinel)
                double miles = kilometersToMiles(kilometers);
                displayConversionResult(kilometers, "km", miles, "mi");
            }
        } else if (direction == 2) {
            // Miles to Kilometers
            double miles = getNumericInput("Enter distance in Miles: ");
            if (!Double.isNaN(miles)) { // Check for valid input (not error sentinel)
                double kilometers = milesToKilometers(miles);
                displayConversionResult(miles, "mi", kilometers, "km");
            }
        } else {
            System.out.println("❌ Invalid choice!\n");
        }
    }
    
    /**
     * Converts Kilometers to Miles
     * Formula: 1 km = 0.621371 miles
     * 
     * @param kilometers the distance in kilometers
     * @return the distance in miles
     */
    private static double kilometersToMiles(double kilometers) {
        return kilometers * 0.621371;
    }
    
    /**
     * Converts Miles to Kilometers
     * Formula: 1 mile = 1.60934 kilometers
     * 
     * @param miles the distance in miles
     * @return the distance in kilometers
     */
    private static double milesToKilometers(double miles) {
        return miles * 1.60934;
    }
    
    /**
     * Handles currency conversion (Naira ↔ Dollar)
     */
    private static void convertCurrency() {
        int direction = getConversionDirection("Naira (₦) ↔ Dollar ($)");
        
        if (direction == 1) {
            // Naira to Dollar
            double naira = getNumericInput("Enter amount in Naira (₦): ");
            if (!Double.isNaN(naira)) { // Check for valid input (not error sentinel)
                double dollar = nairaToDollar(naira);
                displayConversionResult(naira, "₦", dollar, "$");
            }
        } else if (direction == 2) {
            // Dollar to Naira
            double dollar = getNumericInput("Enter amount in Dollar ($): ");
            if (!Double.isNaN(dollar)) { // Check for valid input (not error sentinel)
                double naira = dollarToNaira(dollar);
                displayConversionResult(dollar, "$", naira, "₦");
            }
        } else {
            System.out.println("❌ Invalid choice!\n");
        }
    }
    
    /**
     * Converts Nigerian Naira to US Dollar
     * 
     * @param naira the amount in Naira
     * @return the amount in Dollar
     */
    private static double nairaToDollar(double naira) {
        return naira * NAIRA_TO_DOLLAR;
    }
    
    /**
     * Converts US Dollar to Nigerian Naira
     * 
     * @param dollar the amount in Dollar
     * @return the amount in Naira
     */
    private static double dollarToNaira(double dollar) {
        return dollar * DOLLAR_TO_NAIRA;
    }
    
    /**
     * BONUS CONVERSION: Handles weight conversion (Kilograms ↔ Pounds)
     */
    private static void convertWeight() {
        int direction = getConversionDirection("Kilograms ↔ Pounds");
        
        if (direction == 1) {
            // Kilograms to Pounds
            double kilograms = getNumericInput("Enter weight in Kilograms: ");
            if (!Double.isNaN(kilograms)) { // Check for valid input (not error sentinel)
                double pounds = kilogramsToPounds(kilograms);
                displayConversionResult(kilograms, "kg", pounds, "lbs");
            }
        } else if (direction == 2) {
            // Pounds to Kilograms
            double pounds = getNumericInput("Enter weight in Pounds: ");
            if (!Double.isNaN(pounds)) { // Check for valid input (not error sentinel)
                double kilograms = poundsToKilograms(pounds);
                displayConversionResult(pounds, "lbs", kilograms, "kg");
            }
        } else {
            System.out.println("❌ Invalid choice!\n");
        }
    }
    
    /**
     * Converts Kilograms to Pounds
     * Formula: 1 kg = 2.20462 pounds
     * 
     * @param kilograms the weight in kilograms
     * @return the weight in pounds
     */
    private static double kilogramsToPounds(double kilograms) {
        return kilograms * 2.20462;
    }
    
    /**
     * Converts Pounds to Kilograms
     * Formula: 1 pound = 0.453592 kilograms
     * 
     * @param pounds the weight in pounds
     * @return the weight in kilograms
     */
    private static double poundsToKilograms(double pounds) {
        return pounds * 0.453592;
    }
    
    /**
     * BONUS CONVERSION: Handles length conversion (Meters ↔ Feet)
     */
    private static void convertLength() {
        int direction = getConversionDirection("Meters ↔ Feet");
        
        if (direction == 1) {
            // Meters to Feet
            double meters = getNumericInput("Enter length in Meters: ");
            if (!Double.isNaN(meters)) { // Check for valid input (not error sentinel)
                double feet = metersToFeet(meters);
                displayConversionResult(meters, "m", feet, "ft");
            }
        } else if (direction == 2) {
            // Feet to Meters
            double feet = getNumericInput("Enter length in Feet: ");
            if (!Double.isNaN(feet)) { // Check for valid input (not error sentinel)
                double meters = feetToMeters(feet);
                displayConversionResult(feet, "ft", meters, "m");
            }
        } else {
            System.out.println("❌ Invalid choice!\n");
        }
    }
    
    /**
     * Converts Meters to Feet
     * Formula: 1 meter = 3.28084 feet
     * 
     * @param meters the length in meters
     * @return the length in feet
     */
    private static double metersToFeet(double meters) {
        return meters * 3.28084;
    }
    
    /**
     * Converts Feet to Meters
     * Formula: 1 foot = 0.3048 meters
     * 
     * @param feet the length in feet
     * @return the length in meters
     */
    private static double feetToMeters(double feet) {
        return feet * 0.3048;
    }
    
    /**
     * Displays the conversion result in a formatted, professional way
     * 
     * @param originalValue the original value
     * @param originalUnit the unit of the original value
     * @param convertedValue the converted value
     * @param convertedUnit the unit of the converted value
     */
    private static void displayConversionResult(double originalValue, String originalUnit, 
                                                double convertedValue, String convertedUnit) {
        System.out.println("\n╔═════════════════════════════════════╗");
        System.out.println("║      CONVERSION RESULT            ║");
        System.out.println("╠═════════════════════════════════════╣");
        System.out.printf("║  Input:   %12.4f %-16s║%n", originalValue, originalUnit);
        System.out.println("║          ↓                         ║");
        System.out.printf("║  Output:  %12.4f %-16s║%n", convertedValue, convertedUnit);
        System.out.println("╚═════════════════════════════════════╝\n");
    }
    
    /**
     * Displays a farewell message when the user exits
     */
    private static void displayExitMessage() {
        System.out.println("\n╔═════════════════════════════════════╗");
        System.out.println("║  Thank you for using Unit Converter! ║");
        System.out.println("║      Program Terminated            ║");
        System.out.println("╚═════════════════════════════════════╝");
    }
}
