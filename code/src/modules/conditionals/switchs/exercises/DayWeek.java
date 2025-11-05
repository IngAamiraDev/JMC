/**
 * Author: IngAamira
 * Date: 2025-10-29
 *
 * Title: Day of the Week Example
 *
 * Description:
 * Demonstrates two different approaches (Switch Expression and If-Else Chain)
 * to map an integer value (0–6) to its corresponding day of the week.
 * Any number outside this range is considered invalid.
 *
 * Learning Objectives:
 * --------------------
 * 1. Use of enhanced switch expressions with `yield` for clarity.
 * 2. Comparison between `switch` and `if-else` structures.
 * 3. Practice of default case handling and input validation.
 */

package modules.conditionals.switchs.exercises;

public class DayWeek {

    public static void main(String[] args) {

        /* Example using If-Else structure */
        printWeekDay(0);
        printWeekDay(1);
        printWeekDay(2);
        printWeekDay(3);
        printWeekDay(4);
        printWeekDay(5);
        printWeekDay(6);
        printWeekDay(7);

        /* Example using Enhanced Switch */
//        printDayOfWeek(0);
//        printDayOfWeek(1);
//        printDayOfWeek(2);
//        printDayOfWeek(3);
//        printDayOfWeek(4);
//        printDayOfWeek(5);
//        printDayOfWeek(6);
//        printDayOfWeek(7);
    }

    /**
     * Prints the name of the day using an enhanced switch expression.
     *
     * @param day an integer representing the day of the week (0–6)
     */
    public static void printDayOfWeek(int day) {

        String dayOfWeek = switch (day) {
            case 0 -> { yield "Sunday"; }
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> { yield "Invalid Day"; }
        };

        System.out.println(day + " stands for " + dayOfWeek);
    }

    /**
     * Prints the name of the day using a traditional if-else chain.
     *
     * @param day an integer representing the day of the week (0–6)
     */
    public static void printWeekDay(int day) {

        String dayOfWeek = "Invalid Day";

        if (day == 0) {
            dayOfWeek = "Sunday";
        } else if (day == 1) {
            dayOfWeek = "Monday";
        } else if (day == 2) {
            dayOfWeek = "Tuesday";
        } else if (day == 3) {
            dayOfWeek = "Wednesday";
        } else if (day == 4) {
            dayOfWeek = "Thursday";
        } else if (day == 5) {
            dayOfWeek = "Friday";
        } else if (day == 6) {
            dayOfWeek = "Saturday";
        }

        System.out.println(day + " stands for " + dayOfWeek);
    }
}

/*
 * Review Notes:
 * -------------
 * - The enhanced `switch` is more concise and expressive, ideal for mapping fixed values.
 * - The `if-else` structure works well for simple or small condition sets but becomes verbose.
 * - The `default` case ensures safety when handling unexpected inputs.
 *
 * Example Outputs:
 * ----------------
 * 0 → "0 stands for Sunday"
 * 3 → "3 stands for Wednesday"
 * 7 → "7 stands for Invalid Day"
 *
 * Good Practice Tip:
 * ------------------
 * Keep a consistent convention:
 * - Sunday as 0 aligns with Java’s `Calendar.SUNDAY` constant.
 * - If working with user input, consider validating and normalizing before mapping.
 */
