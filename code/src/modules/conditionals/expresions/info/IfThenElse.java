/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: If-Then-Else Conditional Example
 *
 * Description:
 * Demonstrates the use of the if-then-else control structure in Java.
 * The program checks the value of an integer variable and executes
 * different blocks of code depending on whether it matches specific conditions.
 *
 * Key Concepts:
 * 1. The 'if' statement tests a boolean condition (true or false).
 * 2. The 'else if' allows checking multiple conditions sequentially.
 * 3. The 'else' block runs when none of the above conditions are true.
 * 4. This structure is commonly used for decision-making logic.
 */

package modules.conditionals.expresions.info;

public class IfThenElse {
    public static void main(String[] args) {

        int value = 3; // Variable to be evaluated

        // Conditional structure that checks multiple cases
        if (value == 1) {
            System.out.println("Value was 1");
        } else if (value == 2) {
            System.out.println("Value was 2");
        } else {
            System.out.println("Was not 1 or 2");
        }
    }
}

/*
 * Review Notes:
 * -------------
 * - 'if' evaluates a condition that must result in true or false.
 * - 'else if' allows checking additional conditions in order.
 * - 'else' runs only if all previous conditions are false.
 * - Comparison operators (==, !=, >, <, >=, <=) are typically used.
 *
 * Example Outputs:
 * ----------------
 * If value = 1 → "Value was 1"
 * If value = 2 → "Value was 2"
 * If value = 3 → "Was not 1 or 2"
 *
 * Tip:
 * ----
 * Use 'switch' when comparing the same variable to multiple fixed values,
 * but prefer 'if-else' when checking ranges or complex boolean expressions.
 */
