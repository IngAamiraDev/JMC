package modules.conditionals.looping.exercises;

/**
 * Title: Summing Odd Numbers in a Specified Range
 * Author: IngAamira
 *
 * Description:
 * This program demonstrates how to use loops and conditional logic to process a numeric range.
 * It calculates the sum of all odd numbers between two given limits (inclusive).
 *
 * Notes for Review:
 * - The program defines two methods:
 *   1. {@code isOdd(int number)} → Determines whether a given number is odd.
 *   2. {@code sumOdd(int start, int end)} → Calculates the sum of all odd numbers in a range.
 * - Validation checks ensure both start and end values are positive and that end ≥ start.
 * - If inputs are invalid, the method returns -1 as an error indicator.
 * - Uses modular arithmetic (% operator) to detect odd numbers efficiently.
 */
public class SumOddRange {

    public static void main(String[] args) {
        // Test cases demonstrating different valid and invalid inputs
        System.out.println(sumOdd(1, 100));    // Expected output: 2500
        System.out.println(sumOdd(-1, 100));   // Expected output: -1 (invalid input)
        System.out.println(sumOdd(100, 100));  // Expected output: 0  (no odd numbers)
        System.out.println(sumOdd(13, 13));    // Expected output: 13 (single odd number)
        System.out.println(sumOdd(100, -100)); // Expected output: -1 (invalid input)
        System.out.println(sumOdd(100, 1000)); // Expected output: 247500
    }

    /**
     * Determines whether a number is odd.
     *
     * @param number The integer to check.
     * @return true if the number is odd and greater than 0; false otherwise.
     *
     * Explanation:
     * - Negative or zero values are not considered valid input.
     * - A number is odd if it is not evenly divisible by 2 (i.e., remainder != 0).
     */
    public static boolean isOdd(int number) {
        if (number <= 0) {
            return false;
        }
        return number % 2 != 0;
    }

    /**
     * Calculates the sum of all odd numbers within a given range (inclusive).
     *
     * @param start The starting integer of the range.
     * @param end   The ending integer of the range.
     * @return The sum of all odd numbers in the range, or -1 if the input is invalid.
     *
     * Validation Rules:
     * - Both start and end must be positive integers (> 0).
     * - The end value must be greater than or equal to the start value.
     *
     * Implementation Details:
     * - The method uses a for loop to iterate through all integers in the range.
     * - For each number, it calls {@code isOdd()} to determine if it should be added.
     * - Returns -1 when the range is invalid.
     */
    public static int sumOdd(int start, int end) {
        if (end < start || start <= 0 || end <= 0) {
            return -1; // Invalid range
        }

        int sum = 0;

        // Loop through the range and add only odd numbers
        for (int i = start; i <= end; i++) {
            if (isOdd(i)) {
                sum += i;
            }
        }
        return sum;
    }

}