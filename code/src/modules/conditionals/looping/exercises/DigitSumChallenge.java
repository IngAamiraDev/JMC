package modules.conditionals.looping.exercises;

/**
 * Title: Digit Sum Challenge
 * Author: IngAamira
 *
 * Description:
 * This program defines a method to calculate the sum of all digits in a given integer.
 * It demonstrates how to use loops, division, and the modulo operator to extract and process each digit.
 *
 * Problem Statement:
 * - Write a method named sumDigits that takes an integer parameter.
 * - If the number is negative, return -1 to indicate invalid input.
 * - Otherwise, return the sum of all its digits.
 *
 * Example:
 *   sumDigits(1234) → 10   (1 + 2 + 3 + 4)
 *   sumDigits(-125) → -1   (invalid input)
 *   sumDigits(4)    → 4
 *   sumDigits(32123) → 11
 *
 * Key Concepts:
 * - Using the remainder operator (%) to get the last digit.
 * - Using integer division (/) to remove the last digit.
 * - Employing a while loop for iterative digit extraction.
 */
public class DigitSumChallenge {

    public static void main(String[] args) {

        System.out.println("The sum of the digits in number 1234 is " + sumDigits(1234));
        System.out.println("The sum of the digits in number -125 is " + sumDigits(-125));
        System.out.println("The sum of the digits in number 4 is " + sumDigits(4));
        System.out.println("The sum of the digits in number 32123 is " + sumDigits(32123));
    }

    /**
     * Calculates the sum of all digits in a given integer.
     *
     * @param number The integer whose digits will be summed.
     * @return The sum of digits if the number is non-negative, or -1 if invalid input.
     */
    public static int sumDigits(int number) {

        // Return -1 for invalid (negative) input
        if (number < 0) {
            return -1;
        }

        int sum = 0;

        // Extract and add digits until the number is reduced to a single digit
        while (number > 9) {
            sum += (number % 10);  // Add the last digit
            number = number / 10;  // Remove the last digit
        }

        // Add the last remaining digit
        sum += number;

        return sum;
    }
}
