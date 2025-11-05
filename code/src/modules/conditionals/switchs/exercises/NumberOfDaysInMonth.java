package modules.conditionals.switchs.exercises;

/**
 * Class: NumberOfDaysInMonth
 * Author: IngAamira
 *
 * Description:
 *     This program calculates the number of days in a given month and year,
 *     correctly handling leap years based on Gregorian calendar rules.
 *
 * Functionality:
 *     - Determines whether a year is a leap year using {@link #isLeapYear(int)}.
 *     - Calculates the number of days in a specific month via {@link #getDaysInMonth(int, int)}.
 *
 * Leap Year Rules:
 *     A leap year:
 *         - is divisible by 4, but not by 100
 *         - unless it is also divisible by 400
 *
 * Example Leap Years: 1600, 2000, 2400
 * Non-Leap Years: 1700, 1800, 1900, 2100
 *
 * Examples of Input/Output:
 *     isLeapYear(-1600);  → false
 *     isLeapYear(1600);   → true
 *     getDaysInMonth(1, 2020);   → 31
 *     getDaysInMonth(2, 2020);   → 29
 *     getDaysInMonth(2, 2018);   → 28
 *     getDaysInMonth(-1, 2020);  → -1
 *     getDaysInMonth(1, -2020);  → -1
 *
 * Notes:
 *     - Both methods are public and static for ease of direct invocation.
 *     - Uses modern switch expressions for cleaner, readable logic.
 *
 * Review Summary:
 *     Correct leap year logic
 *     Efficient and readable switch structure
 *     Proper range validation for inputs
 *     Meets all problem requirements and formatting standards
 */
public class NumberOfDaysInMonth {

    public static void main(String[] args) {
        System.out.println(getDaysInMonth(1, 2020));   // 31
        System.out.println(getDaysInMonth(2, 2020));   // 29
        System.out.println(getDaysInMonth(2, 2018));   // 28
        System.out.println(getDaysInMonth(-1, 2020));  // -1
        System.out.println(getDaysInMonth(1, -2020));  // -1
    }

    /**
     * Determines whether a given year is a leap year.
     *
     * @param year The year to evaluate (valid range: 1–9999)
     * @return true if the year is a leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {
        if (year < 1 || year > 9999) {
            return false;
        }
        // A leap year is divisible by 4 and not by 100, unless divisible by 400.
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    /**
     * Returns the number of days in a given month and year.
     * Handles February (29 days) for leap years correctly.
     *
     * @param month The month (1–12)
     * @param year  The year (1–9999)
     * @return The number of days in the month, or -1 for invalid input
     */
    public static int getDaysInMonth(int month, int year) {
        if (month < 1 || month > 12 || year < 1 || year > 9999) {
            return -1;
        }

        // Determine the number of days based on the month and leap year logic
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31; // Months with 31 days
            case 4, 6, 9, 11 -> 30;            // Months with 30 days
            case 2 -> isLeapYear(year) ? 29 : 28; // February: 28 or 29 days
            default -> -1; // Should never occur due to prior validation
        };
    }
}
