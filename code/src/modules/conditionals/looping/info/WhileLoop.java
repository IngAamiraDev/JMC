package modules.conditionals.looping.info;

/**
 * Title: Demonstrating While and Do-While Loops in Java
 * Author: IngAamira
 *
 * Description:
 * This program illustrates the differences between the three main loop types in Java:
 * - for loop
 * - while loop
 * - do-while loop
 *
 * Notes for Review:
 * - The for loop runs a known number of iterations.
 * - The while loop checks the condition **before** each iteration.
 * - The do-while loop checks the condition **after** executing the loop body, so it runs at least once.
 *
 * Each section demonstrates how control flow, conditions, and counters work together.
 */
public class WhileLoop {
    public static void main(String[] args) {

        // -------------------- For Loop Example --------------------
        // Executes when the number of iterations is known in advance.
        // Prints numbers 1 through 5.
        for (int i = 1; i <= 5; i++) {
            System.out.println("For Loop Count: " + i);
        }

        // -------------------- While Loop Example --------------------
        // The while loop runs only when the condition is true at the start.
        // In this example, isReady = false, so the loop will not execute at all.
        int j = 1;
        boolean isReady = false;

        while (isReady) {
            if (j > 5) {
                break; // Exits the loop if j exceeds 5
            }
            System.out.println("While Loop Count: " + j);
            j++;
            isReady = (j > 0); // Condition always true once j > 0, but unreachable here
        }

        // -------------------- Do-While Loop Example --------------------
        // The do-while loop always executes at least once,
        // because the condition is checked after the body is executed.
        int count = 1;
        boolean isReady2 = false;

        do {
            if (count > 5) {
                break; // Prevents infinite looping
            }
            System.out.println("Do While Loop Count: " + count);
            count++;
            isReady2 = (count > 0); // Condition remains true, but safe due to break
        } while (isReady2);
    }
}
