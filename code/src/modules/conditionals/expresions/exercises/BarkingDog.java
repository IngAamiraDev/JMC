/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Barking Dog - Boolean Logic Practice
 *
 * Description:
 * This program simulates a scenario where a dog barks at different hours of the day.
 * The goal is to determine whether we should wake up based on two conditions:
 *   1. Whether the dog is barking.
 *   2. The current hour of the day (0–23).
 *
 * Logic:
 * -------
 * - We should wake up only if:
 *     a) The dog is barking.
 *     b) The hour is before 8 or after 22.
 * - If the `hourOfDay` is invalid (<0 or >23), the method returns false.
 *
 * Learning Objectives:
 * --------------------
 * 1. Understand boolean logic and conditional (if-else) statements.
 * 2. Apply logical operators (`&&`, `||`) in decision-making.
 * 3. Practice writing methods that return boolean values.
 */

package modules.conditionals.expresions.exercises;

public class BarkingDog {
    public static void main(String[] args) {

        // Test cases for the shouldWakeUp method
        System.out.println(shouldWakeUp(true, 1));   // Expected: true (barking before 8)
        System.out.println(shouldWakeUp(false, 2));  // Expected: false (not barking)
        System.out.println(shouldWakeUp(true, 8));   // Expected: false (not before 8)
        System.out.println(shouldWakeUp(true, -1));  // Expected: false (invalid hour)
    }

    /**
     * Determines whether we should wake up based on the dog's barking and time of day.
     *
     * @param barking   true if the dog is barking, false otherwise.
     * @param hourOfDay the current hour (0 to 23 inclusive).
     * @return true if we should wake up (dog barking before 8 or after 22), false otherwise.
     */
    public static boolean shouldWakeUp(boolean barking, int hourOfDay) {

        // Validate the hour range (must be between 0 and 23)
        if (hourOfDay < 0 || hourOfDay > 23) {
            return false;
        }

        // Wake up only if the dog is barking during early or late hours
        if (barking && (hourOfDay < 8 || hourOfDay > 22)) {
            return true;
        }

        // Default case: no need to wake up
        return false;
    }
}

/*
 * Review Notes:
 * -------------
 * - Demonstrates boolean logic and the use of `if` conditions with compound expressions.
 * - The `&&` operator ensures both conditions must be true to wake up.
 * - The `||` operator allows for multiple hour conditions (before 8 OR after 22).
 * - Input validation prevents out-of-range hours from producing incorrect results.
 *
 * Example Scenarios:
 * ------------------
 * shouldWakeUp(true, 1)  → true  (barking early morning)
 * shouldWakeUp(false, 2) → false (no barking)
 * shouldWakeUp(true, 8)  → false (after 8, no need to wake)
 * shouldWakeUp(true, -1) → false (invalid hour)
 *
 * Tip for Beginners:
 * ------------------
 * When multiple conditions are combined, use parentheses for clarity.
 * Example: (barking && (hourOfDay < 8 || hourOfDay > 22))
 */
