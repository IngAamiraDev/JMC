/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Switch Statement Example
 *
 * Description:
 * This program demonstrates the use of the 'switch' statement in Java.
 * A switch statement allows the program to execute different blocks of code
 * based on the value of an expression (in this case, an integer).
 *
 * Key Concepts:
 * 1. Each 'case' label compares a value with the switch expression.
 * 2. 'break' exits the switch block; without it, execution continues ("fall-through").
 * 3. The 'default' case runs when no other case matches.
 */

package modules.conditionals.switchs.info;

public class TraditionalSwitch {

    public static void main(String[] args) {
        int switchValue = 3; // The value that determines which case runs

        // Switch statement evaluates switchValue and matches the correct case
        switch (switchValue) {
            case 1:
                System.out.println("Value was 1");
                break; // Stops execution here if case 1 matches

            case 2:
                System.out.println("Value was 2");
                break; // Stops execution here if case 2 matches

            // Multiple cases can be grouped if they share the same action
            case 3:
            case 4:
            case 5:
                System.out.println("Was a 3, a 4, or a 5");
                System.out.println("Actually it was a " + switchValue);
                break;

            // The default case runs if none of the above cases match
            default:
                System.out.println("Was not 1, 2, 3, 4, or 5");
        }
    }
}

/*
 * Review Notes:
 * -------------
 * - The switch statement compares one expression to multiple possible values.
 * - 'break' prevents fall-through (unintended execution of subsequent cases).
 * - Grouping cases (3, 4, 5) is useful when they should perform the same action.
 * - 'default' is optional but recommended for handling unexpected input.
 *
 * Example output:
 * ---------------
 * Was a 3, a 4, or a 5
 * Actually it was a 3
 */
