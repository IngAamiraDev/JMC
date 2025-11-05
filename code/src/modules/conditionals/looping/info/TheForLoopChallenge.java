package modules.conditionals.looping.info;

/**
 * Title: For Loop Challenge — Prime Numbers
 * Author: IngAamira
 *
 * Description:
 * This program demonstrates how to use a for loop to identify prime numbers within a specific range.
 * It prints the first three prime numbers between 10 and 50 using an iterative approach.
 *
 * Notes for Review:
 * - The loop combines two conditions: it stops when either the range (i <= 50) ends or
 *   when three prime numbers are found (count < 3).
 * - The 'isPrime' method determines whether a number is prime by checking divisibility
 *   up to its square root.
 * - Efficiency: Checking up to √n significantly reduces the number of iterations compared to checking all numbers < n.
 * - Prime definition: A number greater than 1 that has no positive divisors other than 1 and itself.
 */
public class TheForLoopChallenge {
    public static void main(String[] args) {

        // Variable to count how many prime numbers have been found
        int count = 0;

        // Loop through numbers from 10 to 50 until 3 primes are found
        for (int i = 10; count < 3 && i <= 50; i++) {
            if (isPrime(i)) {
                System.out.println(i + " is a prime number.");
                count++; // Increment the count when a prime is found
            }
        }
    }

    /**
     * Determines whether a given integer is a prime number.
     *
     * @param wholeNumber The number to test for primality.
     * @return true if the number is prime, false otherwise.
     *
     * Logic Summary:
     * - Numbers <= 2 are treated as a special case: only 2 is prime.
     * - For other numbers, the method checks divisibility from 2 up to √n.
     *   If a divisor is found, the number is not prime.
     */
    public static boolean isPrime(int wholeNumber) {
        if (wholeNumber <= 2) {
            return (wholeNumber == 2); // 2 is prime, numbers < 2 are not
        }

        // Loop from 2 up to the square root of the number
        for (int i = 2; i <= Math.sqrt(wholeNumber); i++) {
            if (wholeNumber % i == 0) {
                return false; // Found a divisor → not prime
            }
        }

        return true; // No divisors found → prime
    }
}
