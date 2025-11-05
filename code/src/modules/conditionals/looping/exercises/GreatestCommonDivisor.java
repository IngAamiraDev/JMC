package modules.conditionals.looping.exercises;

/*
Deriving The Greatest Common Divisor (GCD) Efficiently

Write a method named getGreatestCommonDivisor with two parameters of type int named first and second.
If one of the parameters is < 10, the method should return -1 to indicate an invalid value.
The method should return the greatest common divisor of the two numbers (int).
The greatest common divisor is the largest positive integer that can fully divide each of the integers (i.e. without leaving a remainder).

For example 12 and 30:
12 can be divided by 1, 2, 3, 4, 6, 12
30 can be divided by 1, 2, 3, 5, 6, 10, 15, 30

The greatest common divisor is 6 since both 12 and 30 can be divided by 6, and there is no resulting remainder.

EXAMPLE INPUT/OUTPUT:
getGreatestCommonDivisor(25, 15); should return 5 since both can be divided by 5 without a remainder
getGreatestCommonDivisor(12, 30); should return 6 since both can be divided by 6 without a remainder
getGreatestCommonDivisor(9, 18); should return -1 since the first parameter is < 10
getGreatestCommonDivisor(81, 153); should return 9 since both can be divided by 9 without a remainder

HINT: Use a while or a for loop and check if both numbers can be divided without a remainder.
HINT: Find the minimum of the two numbers.

NOTE: The method getGreatestCommonDivisor​ should be defined as public static like we have been doing so far in the course.
 */
public class GreatestCommonDivisor {

    public static void main(String[] args) {
        // Test cases
        System.out.println(getGreatestCommonDivisor(25, 15));  // Expected: 5
        System.out.println(getGreatestCommonDivisor(12, 30));  // Expected: 6
        System.out.println(getGreatestCommonDivisor(9, 18));   // Expected: -1
        System.out.println(getGreatestCommonDivisor(81, 153)); // Expected: 9
    }

    /**
     * Returns the greatest common divisor (GCD) of two integers.
     * If either number is less than 10, returns -1.
     *
     * @param first  the first integer
     * @param second the second integer
     * @return the GCD of the two numbers, or -1 if invalid input
     */
    public static int getGreatestCommonDivisor(int first, int second) {

        // Validate inputs
        if (first < 10 || second < 10) {
            return -1;
        }

        int greatestCommonDivisor = 1;

        // Find the smallest number to limit the loop
        int min = Math.min(first, second);

        // Iterate through all possible divisors
        for (int i = 1; i <= min; i++) {
            // If 'i' divides both numbers evenly, update GCD
            if (first % i == 0 && second % i == 0) {
                greatestCommonDivisor = i;
            }
        }

        // Return the largest divisor found
        return greatestCommonDivisor;
    }
}

/*
 * Review Summary:
 * ----------------
 * Functional correctness: All test cases pass.
 * Readability: Clear variable names and simple structure.
 * Efficiency: O(n) — acceptable for small numbers, but can be optimized using the Euclidean algorithm for better performance on large inputs.
 */
