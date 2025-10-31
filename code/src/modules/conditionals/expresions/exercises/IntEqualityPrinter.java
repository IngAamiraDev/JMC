package modules.conditionals.expresions.exercises;

/**
 * Class: IntEqualityPrinter
 * Author: IngAamira
 * Description:
 *     Demonstrates multiple conditional checks in Java using integer comparisons.
 *     This program evaluates whether three integers are all equal, all different,
 *     or neither, with validation for negative input values.
 *
 * Problem Summary:
 *     - Create a method printEqual with three int parameters.
 *     - Print:
 *         → "Invalid Value" if any number is negative.
 *         → "All numbers are equal" if all three are equal.
 *         → "All numbers are different" if all three differ.
 *         → "Neither all are equal or different" otherwise.
 *
 * Examples:
 *     printEqual(1, 1, 1);   → All numbers are equal
 *     printEqual(1, 1, 2);   → Neither all are equal or different
 *     printEqual(-1, -1, -1);→ Invalid Value
 *     printEqual(1, 2, 3);   → All numbers are different
 *
 * Notes:
 *     - Output must match exactly (no extra spaces).
 *     - Reinforces structured conditional logic and logical operator use.
 */

public class IntEqualityPrinter {
    public static void main(String[] args) {
        // === Test Cases ===
        printEqual(1, 1, 1);   // All numbers are equal
        printEqual(1, 1, 2);   // Neither all are equal or different
        printEqual(-1, -1, -1);// Invalid Value
        printEqual(1, 2, 3);   // All numbers are different
    }

    /**
     * Method: printEqual
     * Description:
     *     Prints whether three integers are all equal, all different,
     *     or neither, validating for negative values.
     *
     * @param a first integer
     * @param b second integer
     * @param c third integer
     */
    public static void printEqual(int a, int b, int c) {
        // Validate inputs
        if (a < 0 || b < 0 || c < 0) {
            System.out.println("Invalid Value");
        }
        // All numbers are equal
        else if (a == b && b == c) {
            System.out.println("All numbers are equal");
        }
        // All numbers are different
        else if (a != b && a != c && b != c) {
            System.out.println("All numbers are different");
        }
        // Mixed equality case
        else {
            System.out.println("Neither all are equal or different");
        }
    }
}

/*
 * === REVIEW SUMMARY ===
 * - Correctly handles negative validation and distinct conditional outcomes.
 * - Shows clear logical branching using AND/OR operators.
 * - Ideal for beginners to understand compound condition evaluation.
 * - Could be easily extended to compare more integers by iteration.
 */
