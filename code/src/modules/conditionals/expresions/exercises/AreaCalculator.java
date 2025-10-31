/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Area Calculator for Circle and Rectangle
 *
 * Description:
 * This program demonstrates method overloading in Java by defining two
 * versions of the `area()` method to calculate:
 *  - The area of a circle, given a radius.
 *  - The area of a rectangle, given its width and height.
 *
 * Validation:
 * ------------
 * Both methods return `-1.0` when provided with negative values, which
 * represents an invalid geometric input.
 *
 * Learning Objectives:
 * --------------------
 * 1. Understand how to use method overloading in Java.
 * 2. Apply conditional logic to validate input values.
 * 3. Use the `Math.PI` constant for circle area calculations.
 */

package modules.conditionals.expresions.exercises;

public class AreaCalculator {
    public static void main(String[] args) {

        // Testing both overloaded methods
        System.out.println(area(5.0));          // Expected Output: 78.53981633974483
        System.out.println(area(-1));           // Expected Output: -1.0
        System.out.println(area(5.0, 4.0));     // Expected Output: 20.0
        System.out.println(area(-1.0, 4.0));    // Expected Output: -1.0
    }

    /**
     * Calculates the area of a circle.
     *
     * Formula: area = π * r²
     *
     * @param radius Circle radius (must be non-negative)
     * @return The area of the circle, or -1.0 if radius < 0
     */
    public static double area(double radius) {
        if (radius < 0) {
            return -1.0; // Invalid input
        }
        return Math.PI * radius * radius;
    }

    /**
     * Calculates the area of a rectangle.
     *
     * Formula: area = width * height
     *
     * @param x Width of the rectangle (must be non-negative)
     * @param y Height of the rectangle (must be non-negative)
     * @return The area of the rectangle, or -1.0 if either x or y < 0
     */
    public static double area(double x, double y) {
        if (x < 0 || y < 0) {
            return -1.0; // Invalid input
        }
        return x * y;
    }
}

/*
 * Review Notes:
 * -------------
 * - Demonstrates **method overloading**: two methods with the same name but different parameters.
 * - `Math.PI` provides a precise and consistent value for π.
 * - Validation prevents invalid geometrical calculations by checking for negative inputs.
 *
 * Example Results:
 * ----------------
 * Input: area(5.0)       → Output: 78.53981633974483
 * Input: area(-1)        → Output: -1.0
 * Input: area(5.0, 4.0)  → Output: 20.0
 * Input: area(-1.0, 4.0) → Output: -1.0
 *
 * Best Practice Tip:
 * ------------------
 * In real-world applications, consider throwing an `IllegalArgumentException`
 * instead of returning -1.0 to make error handling more robust.
 */
