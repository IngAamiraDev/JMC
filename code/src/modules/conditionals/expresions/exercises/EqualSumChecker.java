package modules.conditionals.expresions.exercises;

/**
 * Class: EqualSumChecker
 * Author: IngAamira
 * Description:
 *     Demonstrates the use of arithmetic and comparison operations in Java.
 *     This program checks whether the sum of two integers equals a third integer.
 *
 * Problem Summary:
 *     Create a method hasEqualSum that takes three integers and returns true
 *     if (first + second) equals third, otherwise returns false.
 *
 * Examples:
 *     hasEqualSum(1, 1, 1)  → false (1 + 1 ≠ 1)
 *     hasEqualSum(1, 1, 2)  → true  (1 + 1 = 2)
 *     hasEqualSum(1, -1, 0) → true  (1 + (-1) = 0)
 *
 * Notes:
 *     - Reinforces use of arithmetic expressions and boolean return logic.
 *     - Simple, efficient, and easy to test method.
 */

public class EqualSumChecker {
    public static void main(String[] args) {
        // === Test Cases ===
        System.out.println(hasEqualSum(1, 1, 1));  // false
        System.out.println(hasEqualSum(1, 1, 2));  // true
        System.out.println(hasEqualSum(1, -1, 0)); // true
    }

    /**
     * Method: hasEqualSum
     * Description:
     *     Checks whether the sum of the first two integers equals the third integer.
     *
     * @param first  the first integer
     * @param second the second integer
     * @param third  the third integer to compare against
     * @return boolean true if (first + second) equals third, otherwise false
     */
    public static boolean hasEqualSum(int first, int second, int third) {
        // Compute and compare the sum directly
        return (first + second) == third;
    }
}

/*
 * === REVIEW SUMMARY ===
 * - Reinforces conditional and arithmetic logic in Java.
 * - Straightforward boolean comparison without complex operators.
 * - Excellent example for beginners to understand return statements.
 * - Could be extended to handle larger numeric types (e.g., long) for broader range.
 */
