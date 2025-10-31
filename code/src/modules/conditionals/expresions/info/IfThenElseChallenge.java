/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: If-Then-Else Challenge Example
 *
 * Description:
 * Demonstrates how multiple conditions can be combined using logical operators (&&)
 * in an if-else statement. The program evaluates the player's score and prints
 * a message based on the score range.
 *
 * Key Concepts:
 * 1. Logical AND (&&) combines multiple conditions that must all be true.
 * 2. The 'else if' structure checks conditions sequentially until one is true.
 * 3. Variables like score, levelCompleted, and bonus are declared but not all used yet.
 * 4. This code could later be expanded to include a scoring system using these variables.
 */

package modules.conditionals.expresions.info;

public class IfThenElseChallenge {
    public static void main(String[] args) {

        boolean gameOver = true;   // Indicates whether the game is finished
        int score = 800;           // Player’s score
        int levelCompleted = 5;    // Number of levels completed
        int bonus = 100;           // Bonus points

        // Evaluate the player's score using multiple conditional checks
        if (score < 5000 && score > 1000) {
            System.out.println("Your score was less than 5000 but greater than 1000");
        } else if (score < 1000) {
            System.out.println("Your score was less than 1000");
        } else {
            System.out.println("Got here");
        }
    }
}

/*
 * Review Notes:
 * -------------
 * - Logical AND (&&): Both conditions must be true for the expression to be true.
 *   Example: (score < 5000 && score > 1000)
 * - The first matching condition executes; remaining blocks are skipped.
 * - 'else' runs only when none of the previous conditions are true.
 * - Variables like levelCompleted and bonus are declared but not used yet.
 *   They could later be used to calculate a final score when gameOver is true.
 *
 * Example Outputs:
 * ----------------
 * If score = 800  → "Your score was less than 1000"
 * If score = 3000 → "Your score was less than 5000 but greater than 1000"
 * If score = 6000 → "Got here"
 *
 * Tip:
 * ----
 * Combine logical operators (&&, ||) carefully — parentheses improve readability.
 * Example: if ((score > 1000 && score < 5000) || bonus > 500)
 *
 * Common Pitfall:
 * ---------------
 * Avoid overlapping conditions (e.g., score < 5000 in multiple branches),
 * as it can cause unreachable code or logical confusion.
 */
