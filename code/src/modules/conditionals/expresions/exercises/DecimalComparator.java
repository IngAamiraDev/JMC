package modules.conditionals.expresions.exercises;

/**
 * Class: DecimalComparator
 * Author: IngAamira
 * Description:
 *     Demonstrates precision comparison between two floating-point numbers up to three decimal places.
 *     This exercise practices type casting, floating-point arithmetic, and conditional logic.
 *
 * Problem Summary:
 *     Create a method areEqualByThreeDecimalPlaces that returns true if two double numbers
 *     are equal up to three decimal places, otherwise returns false.
 *
 * Examples:
 *     areEqualByThreeDecimalPlaces(-3.1756, -3.175) → true
 *     areEqualByThreeDecimalPlaces(3.175, 3.176)   → false
 *     areEqualByThreeDecimalPlaces(3.0, 3.0)       → true
 *     areEqualByThreeDecimalPlaces(-3.123, 3.123)  → false
 *
 * Notes:
 *     - Floating-point comparisons can be tricky due to precision issues.
 *     - Multiplying by 1000 and casting to int removes digits beyond the third decimal place.
 */

public class DecimalComparator {
    public static void main(String[] args) {
        // === Test Cases ===
        System.out.println(areEqualByThreeDecimalPlaces(-3.1756, -3.175)); // true
        System.out.println(areEqualByThreeDecimalPlaces(3.175, 3.176));   // false
        System.out.println(areEqualByThreeDecimalPlaces(3.0, 3.0));       // true
        System.out.println(areEqualByThreeDecimalPlaces(-3.123, 3.123));  // false
    }

    /**
     * Method: areEqualByThreeDecimalPlaces
     * Description:
     *     Compares two double values by truncating them to three decimal places and
     *     checking if they are numerically equal after truncation.
     *
     * @param num1 First double value
     * @param num2 Second double value
     * @return boolean True if both values are equal up to three decimal places, otherwise false
     */
    public static boolean areEqualByThreeDecimalPlaces(double num1, double num2) {
        // Multiply by 1000 to shift decimal places, then cast to int to truncate
        int intNum1 = (int) (num1 * 1000);
        int intNum2 = (int) (num2 * 1000);

        // Compare truncated integer representations
        return intNum1 == intNum2;
    }
}

/*
 * === REVIEW SUMMARY ===
 * - Demonstrates type casting and floating-point handling in Java.
 * - Uses multiplication and truncation for controlled decimal comparison.
 * - A simple and effective way to compare decimals without rounding issues.
 * - Potential enhancement: use Math.floor or BigDecimal for more precision control.
 */
