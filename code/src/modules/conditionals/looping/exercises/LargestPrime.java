package modules.conditionals.looping.exercises;

/*
Identifying The Largest Prime Factor Of A Number

Write a method named getLargestPrime with one parameter of type int named number.
If the number is negative or does not have any prime numbers, the method should return -1 to indicate an invalid value.
The method should calculate the largest prime factor of a given number and return it.

EXAMPLE INPUT/OUTPUT:

getLargestPrime (21); should return 7 since 7 is the largest prime (3 * 7 = 21)
getLargestPrime (217); should return 31 since 31 is the largest prime (7 * 31 = 217)
getLargestPrime (0); should return -1 since 0 does not have any prime numbers
getLargestPrime (45); should return 5 since 5 is the largest prime (3 * 3 * 5 = 45)
getLargestPrime (-1); should return -1 since the parameter is negative

HINT: Since the numbers 0 and 1 are not considered prime numbers, they cannot contain prime numbers.
NOTE: The method getLargestPrime ​should be defined as public static like we have been doing so far in the course.
 */
public class LargestPrime {

    public static void main(String[] args) {
        System.out.println(getLargestPrime(21));   // Expected: 7
        System.out.println(getLargestPrime(217));  // Expected: 31
        System.out.println(getLargestPrime(0));    // Expected: -1
        System.out.println(getLargestPrime(45));   // Expected: 5
        System.out.println(getLargestPrime(-1));   // Expected: -1
    }

    /**
     * Returns the largest prime factor of a given number.
     *
     * @param number the integer to evaluate
     * @return the largest prime factor, or -1 if number < 2
     */
    public static int getLargestPrime(int number) {

        // Validate input
        if (number < 2) {
            return -1;
        }

        int largestPrime = -1;

        // Check divisors from 2 up to number
        for (int i = 2; i <= number; i++) {

            // While divisible by i, divide and mark i as a prime factor
            while (number % i == 0) {
                largestPrime = i;
                number /= i;
            }
        }

        return largestPrime;
    }
}

/*
 * Review Summary:
 * ----------------
 * Logic: Correct and efficient for small to medium-sized inputs.
 * Readability: Clear and well-structured with meaningful names.
 * Validation: Proper handling for numbers < 2.
 * Complexity: O(√n) if optimized, O(n) in current form — acceptable for exercises.
 * Suggestion: For large numbers, limit iteration to √number for performance gains.
 */
