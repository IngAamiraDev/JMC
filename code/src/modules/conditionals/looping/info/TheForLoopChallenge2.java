package modules.conditionals.looping.info;
/**
 * TheForLoopChallenge2
 *
 * This program finds the first five numbers between 1 and 1000 that are
 * divisible by both 3 and 5. It counts these numbers and calculates their sum.
 * When five such numbers are found, the loop terminates early using a break statement.
 *
 * Key Concepts:
 * 1. For Loop: Iterates through numbers from 1 to 1000.
 * 2. Modulus Operator (%): Checks for divisibility by both 3 and 5.
 * 3. Conditional Statements: Increments count and sum when a match is found.
 * 4. Break Statement: Exits the loop once five matches are found.
 */
public class TheForLoopChallenge2 {
    public static void main(String[] args) {

        int countOfMatches = 0;
        int sumOfMatches = 0;

        for (int loopNumber = 1; loopNumber <= 1000; loopNumber++) {
            if ((loopNumber % 3 == 0) && (loopNumber % 5 == 0)) {
                countOfMatches++;
                sumOfMatches += loopNumber;
                System.out.println("Found a match: " + loopNumber);
            }

            if (countOfMatches == 5) {
                break;
            }

        }

        System.out.println("Sum: " + sumOfMatches);
    }

}
