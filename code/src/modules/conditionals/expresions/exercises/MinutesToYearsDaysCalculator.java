package modules.conditionals.expresions.exercises;

/**
 * Class: MinutesToYearsDaysCalculator
 * Author: IngAamira
 *
 * Description:
 *     This class provides a method to convert a given number of minutes
 *     into equivalent years and days.
 *
 *     The conversion is based on the following constants:
 *       - 1 hour = 60 minutes
 *       - 1 day  = 24 hours
 *       - 1 year = 365 days
 *
 *     Example conversions:
 *       525600 min  = 1 y and 0 d
 *       1051200 min = 2 y and 0 d
 *       561600 min  = 1 y and 25 d
 *
 * Notes:
 *     - Prints "Invalid Value" if the input minutes < 0.
 *     - Method does not return any value (void).
 *
 * Review Summary:
 *     Meets all requirements.
 *     Handles edge cases correctly.
 *     Clean output format without extra spaces.
 *     Uses clear variable naming and modular arithmetic.
 */
public class MinutesToYearsDaysCalculator {

    public static void main(String[] args) {
        // Test cases
        printYearsAndDays(525600);  // Expected: "525600 min = 1 y and 0 d"
        printYearsAndDays(1051200); // Expected: "1051200 min = 2 y and 0 d"
        printYearsAndDays(561600);  // Expected: "561600 min = 1 y and 25 d"
        printYearsAndDays(-500);    // Expected: "Invalid Value"
    }

    /**
     * Converts a given number of minutes into years and days and prints the result.
     *
     * @param minutes total number of minutes to convert
     */
    public static void printYearsAndDays(long minutes) {

        // Validate input
        if (minutes < 0) {
            System.out.println("Invalid Value");
            return;
        }

        // Constants for conversion
        long minutesInYear = 60 * 24 * 365;  // 525,600
        long minutesInDay = 60 * 24;         // 1,440

        // Calculate years and remaining days
        long years = minutes / minutesInYear;
        long remainingMinutes = minutes % minutesInYear;
        long days = remainingMinutes / minutesInDay;

        // Output result
        System.out.println(minutes + " min = " + years + " y and " + days + " d");
    }
}
