package modules.conditionals.looping.exercises;

import java.util.Scanner;

/**
 * Class: ReadUserInput
 * Author: IngAamira
 *
 * Description:
 * This program reads five numeric inputs from the user,
 * validates that each one is a valid number, and then calculates
 * and displays the total sum of those five numbers.
 *
 * If the user enters a non-numeric value, the program displays
 * "Invalid number" and prompts again for the same counter until
 * five valid numbers have been entered.
 */
public class ReadUserInput {

    /**
     * Main method that executes the program.
     * Prompts the user for five valid numeric inputs and prints their total sum.
     */
    public static void main(String[] args) {

        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        int counter = 1; // Keeps track of how many valid numbers have been entered
        double sum = 0;  // Accumulates the total sum of valid numbers

        // Continue reading input until five valid numbers are entered
        while (counter <= 5) {
            System.out.print("Enter number #" + counter + ": ");
            String nextNumber = scanner.nextLine(); // Read user input as a string

            try {
                // Try to convert input to a numeric value
                double number = Double.parseDouble(nextNumber);
                sum += number;  // Add to the total sum
                counter++;      // Move to the next number only if valid
            } catch (NumberFormatException nfe) {
                // If input is invalid (not a number), display error message
                System.out.println("Invalid number");
            }
        }

        // Display the total sum after five valid numbers have been entered
        System.out.println("The sum of the 5 numbers = " + sum);

        // Close the Scanner to release resources
        scanner.close();
    }
}
