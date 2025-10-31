/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Number in Word Converter
 *
 * Description:
 * This program demonstrates how to convert an integer number (0–9)
 * into its corresponding word representation using an enhanced `switch` expression.
 * If the number is outside this range (including negatives), the output is "OTHER".
 *
 * Learning Objectives:
 * --------------------
 * 1. Practice using enhanced `switch` expressions with `yield`.
 * 2. Understand how to handle default cases for unexpected inputs.
 * 3. Reinforce the use of static methods for procedural examples.
 */

package modules.conditionals.switchs.exercises;

public class NumberInWord {

    public static void main(String[] args) {

        // Test the method with numbers 0 through 10
        printNumberInWord(0);
        printNumberInWord(1);
        printNumberInWord(2);
        printNumberInWord(3);
        printNumberInWord(4);
        printNumberInWord(5);
        printNumberInWord(6);
        printNumberInWord(7);
        printNumberInWord(8);
        printNumberInWord(9);
        printNumberInWord(10);
    }

    /**
     * Prints the English word equivalent of a given integer number.
     * Uses an enhanced switch expression to map values.
     *
     * @param number The integer to be converted (0–9 expected range).
     *               Any other value prints "OTHER".
     */
    public static void printNumberInWord(int number) {

        String numberInWord = switch (number) {
            case 0 -> { yield "ZERO"; }
            case 1 -> "ONE";
            case 2 -> "TWO";
            case 3 -> "THREE";
            case 4 -> "FOUR";
            case 5 -> "FIVE";
            case 6 -> "SIX";
            case 7 -> "SEVEN";
            case 8 -> "EIGHT";
            case 9 -> "NINE";
            default -> { yield "OTHER"; }
        };

        System.out.println(numberInWord);
    }
}

/*
 * Review Notes:
 * -------------
 * - Enhanced `switch` simplifies syntax by replacing multiple break statements.
 * - The `yield` keyword is required when returning a value from a multi-line case block.
 * - The `default` case ensures coverage for all invalid or unexpected values.
 *
 * Example Outputs:
 * ----------------
 * Input: 0  → Output: ZERO
 * Input: 5  → Output: FIVE
 * Input: 10 → Output: OTHER
 *
 * Best Practice Tip:
 * ------------------
 * If frequent conversions are needed, consider using an Enum (e.g., NumberWord)
 * to store these mappings for better maintainability and type safety.
 */
