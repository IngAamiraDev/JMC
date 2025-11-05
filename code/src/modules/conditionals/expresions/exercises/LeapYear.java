package modules.conditionals.expresions.exercises;

/**
 * Class: LeapYear
 * Author: IngAamira
 * Description:
 *     Implements an accurate leap year calculator to strengthen
 *     conditional logic and modulus-based reasoning.
 *
 * Problem Summary:
 *     Write a method isLeapYear with an integer parameter 'year'
 *     that determines whether it is a leap year according to Gregorian rules.
 *
 * Rules:
 *     1. The year must be in the range 1–9999, otherwise return false.
 *     2. Leap year rules:
 *         - If divisible by 4 → potential leap year.
 *         - If divisible by 100 → must also be divisible by 400 to be leap year.
 *         - Otherwise, not a leap year.
 *
 * Examples:
 *     isLeapYear(-1600) → false  (out of range)
 *     isLeapYear(1600)  → true   (divisible by 400)
 *     isLeapYear(2017)  → false  (not divisible by 4)
 *     isLeapYear(2000)  → true   (divisible by 400)
 *
 * Note:
 *     The method must be public static as per the course standard.
 */

public class LeapYear {

    public static void main(String[] args) {
        // === Test Cases ===
        System.out.println(isLeapYear(-1600)); // false
        System.out.println(isLeapYear(1600));  // true
        System.out.println(isLeapYear(2017));  // false
        System.out.println(isLeapYear(2000));  // true
    }

    /**
     * Method: isLeapYear
     * Description:
     *     Determines if a given year is a leap year following
     *     the standard Gregorian calendar rules.
     *
     * @param year integer year (1–9999)
     * @return true if leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {
        // Validate year range
        if (year < 1 || year > 9999) {
            return false;
        }

        // Leap year condition evaluation
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                return year % 400 == 0;
            } else {
                return true;
            }
        }
        return false;
    }
}

/*
 * === REVIEW SUMMARY ===
 * Correctly follows leap year computation rules.
 * Properly validates input range (1–9999).
 * Nested conditions make logic explicit and readable.
 * Perfect for illustrating modular arithmetic and logical nesting.
 *
 * Key Learning Points:
 * 1. Use of modulus (%) for divisibility checks.
 * 2. Nested if-else for hierarchical decision logic.
 * 3. Importance of input validation before logical evaluation.
 * 4. Efficient short-circuiting for compound leap-year conditions.
 */
