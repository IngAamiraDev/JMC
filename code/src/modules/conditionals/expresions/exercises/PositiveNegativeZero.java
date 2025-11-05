package modules.conditionals.expresions.exercises;

/**
 * Class: PositiveNegativeZero
 * Author: IngAamira
 *
 * Description:
 *     This class determines whether a given integer number is positive,
 *     negative, or zero and prints the corresponding result.
 *
 * Logic:
 *     - Prints "positive" if the number is greater than 0.
 *     - Prints "negative" if the number is less than 0.
 *     - Prints "zero" if the number equals 0.
 *
 * Example Evaluations:
 *     checkNumber(10)  → prints "positive"
 *     checkNumber(-5)  → prints "negative"
 *     checkNumber(0)   → prints "zero"
 *
 * Notes:
 *     - The method does not return a value; it outputs the result directly.
 *     - The code uses simple if-else conditions for clear logic flow.
 *
 * Review Summary:
 *     Correct and efficient conditional structure
 *     Consistent output format
 *     Readable and well-organized method
 */
public class PositiveNegativeZero {

    public static void main(String[] args) {
        checkNumber(10);   // Expected output: positive
        checkNumber(-5);   // Expected output: negative
        checkNumber(0);    // Expected output: zero
    }

    /**
     * Evaluates whether a number is positive, negative, or zero
     * and prints the result accordingly.
     *
     * @param number integer value to evaluate
     */
    public static void checkNumber(int number) {
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
    }
}
