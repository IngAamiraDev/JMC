package modules.conditionals.looping.info;

/**
 * Title: For Loop Example
 * Author: IngAamira
 * Description:
 * Demonstrates the usage of the 'for' loop in different contexts:
 * 1. Counting numbers with a simple integer counter.
 * 2. Calculating interest using multiple interest rates.
 * 3. Breaking out of a loop based on a conditional check.
 *
 * Notes for Review:
 * - A 'for' loop is ideal when the number of iterations is known.
 * - Syntax: for(initialization; condition; update) { ... }
 * - The loop continues executing until the condition evaluates to false.
 * - The 'break' statement immediately exits the loop.
 * - Floating-point loops (like with doubles) may accumulate rounding errors; use caution in precise calculations.
 */
public class TheForLoop {
    public static void main(String[] args) {

        // Example 1: Simple counter loop from 1 to 5
        for (int counter = 1; counter <= 5; counter++) {
            System.out.println(counter);
        }

        // Example 2: Interest calculation for rates 2.0% to 5.0%
        for (double rate = 2.0; rate <= 5.0; rate++) {
            double interestAmount = calculateInterest(10000.0, rate);
            System.out.println("10,000 at " + rate + "% interest = " + interestAmount);
        }

        // Example 3: Loop with floating increments and break condition
        // Demonstrates early loop termination when a condition is met
        for (double i = 7.5; i <= 10; i += 0.25) {
            double interestAmount = calculateInterest(100.00, i);
            if (interestAmount > 8.5) {
                break; // Stops the loop when interest exceeds 8.5
            }
            System.out.println("$100.00 at " + i + "% interest = $" + interestAmount);
        }
    }

    /**
     * Calculates simple interest based on amount and interest rate.
     *
     * @param amount       The principal amount.
     * @param interestRate The interest rate (as a percentage).
     * @return The calculated interest.
     */
    public static double calculateInterest(double amount, double interestRate) {
        return (amount * (interestRate / 100));
    }
}
