/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Enhanced Switch Example (Java 14+)
 *
 * Description:
 * Demonstrates the enhanced switch expression syntax introduced in Java 14 and later.
 * This syntax provides a more concise and expressive way to handle multiple conditions
 * compared to the traditional switch statement.
 *
 * Key Concepts:
 * 1. Uses '->' (arrow syntax) to simplify case statements without 'break'.
 * 2. Multiple case labels can be combined using commas.
 * 3. Switch expressions can return values using 'yield'.
 * 4. Eliminates fall-through errors common in classic switch structures.
 */

package modules.conditionals.switchs.info;

public class EnhancedSwitch {

    public static void main(String[] args) {

        int switchValue = 3;

        // Enhanced switch using arrow syntax (no need for break statements)
        switch (switchValue) {
            case 1 -> System.out.println("Value was 1");
            case 2 -> System.out.println("Value was 2");
            case 3, 4, 5 -> {
                System.out.println("Was a 3, a 4, or a 5");
                System.out.println("Actually it was a " + switchValue);
            }
            default -> System.out.println("Was not 1, 2, 3, 4, or 5");
        }

        // Example usage of a switch expression that returns a value
        String month = "OCTOBER";
        System.out.println(month + " is in the " + getQuarter(month) + " quarter");
    }

    /**
     * Returns the quarter of the year based on the provided month.
     * Demonstrates the use of a switch expression that returns a String.
     *
     * @param month The month name in uppercase (e.g., "JANUARY", "OCTOBER").
     * @return A String representing the quarter ("1st", "2nd", "3rd", "4th") or an error message.
     */
    public static String getQuarter(String month) {

        // Switch expression that yields a value for each matched case
        return switch (month) {
            case "JANUARY", "FEBRUARY", "MARCH" -> { yield "1st"; }
            case "APRIL", "MAY", "JUNE" -> "2nd";
            case "JULY", "AUGUST", "SEPTEMBER" -> "3rd";
            case "OCTOBER", "NOVEMBER", "DECEMBER" -> "4th";
            default -> {
                yield month + " is bad";
            }
        };
    }
}

/*
 * Review Notes:
 * -------------
 * - '->' replaces the traditional ':' and 'break' syntax.
 * - The 'yield' keyword is used to return a value from a case block.
 * - Switch expressions can now be assigned to variables or used in return statements.
 * - This style improves readability and reduces boilerplate code.
 *
 * Example Output:
 * ----------------
 * Was a 3, a 4, or a 5
 * Actually it was a 3
 * OCTOBER is in the 4th quarter
 */
