package modules.conditionals.expresions.exercises;

/**
 * Class: SpeedConverter
 * Author: IngAamira
 *
 * Description:
 *     This class provides methods for converting speeds from kilometers per hour (km/h)
 *     to miles per hour (mi/h), and for printing the conversion results in a readable format.
 *
 * Functionality:
 *     - Converts a given speed from km/h to mi/h using the formula:
 *           milesPerHour = kilometersPerHour / 1.609
 *     - Rounds the result using Math.round().
 *     - Handles invalid inputs (negative speeds) by returning -1 or printing "Invalid Value".
 *
 * Methods:
 *     1. toMilesPerHour(double kilometersPerHour):
 *        - Returns the rounded miles per hour as a long.
 *        - Returns -1 if the input value is negative.
 *
 *     2. printConversion(double kilometersPerHour):
 *        - Prints the conversion result in the format "XX km/h = YY mi/h".
 *        - Prints "Invalid Value" if the input is negative.
 *        - Calls toMilesPerHour() internally for conversion.
 *
 * Example Evaluations:
 *     printConversion(1.5);    → 1.5 km/h = 1 mi/h
 *     printConversion(10.25);  → 10.25 km/h = 6 mi/h
 *     printConversion(-5.6);   → Invalid Value
 *     printConversion(25.42);  → 25.42 km/h = 16 mi/h
 *     printConversion(75.114); → 75.114 km/h = 47 mi/h
 *
 * Notes:
 *     - 1 mile per hour = 1.609 kilometers per hour.
 *     - Math.round() returns the closest long value to the given double.
 *
 * Review Summary:
 *     Correct arithmetic and conversion formula
 *     Proper handling of invalid input
 *     Clean separation between computation and output
 *     Code is easy to read, efficient, and production-ready
 */
public class SpeedConverter {

    public static void main(String[] args) {
        printConversion(1.5);
        printConversion(10.25);
        printConversion(-5.6);
        printConversion(25.42);
        printConversion(75.114);
    }

    /**
     * Converts speed from kilometers per hour to miles per hour.
     * Rounds the result to the nearest whole number.
     *
     * @param kilometersPerHour speed in kilometers per hour
     * @return the converted speed in miles per hour, or -1 if input is invalid
     */
    public static long toMilesPerHour(double kilometersPerHour) {
        if (kilometersPerHour < 0) {
            return -1;
        }
        double milesPerHour = kilometersPerHour / 1.609;
        return Math.round(milesPerHour);
    }

    /**
     * Prints the conversion from kilometers per hour to miles per hour
     * in a formatted string. Displays "Invalid Value" if input is negative.
     *
     * @param kilometersPerHour speed in kilometers per hour
     */
    public static void printConversion(double kilometersPerHour) {
        if (kilometersPerHour < 0) {
            System.out.println("Invalid Value");
        } else {
            long milesPerHour = toMilesPerHour(kilometersPerHour);
            System.out.println(kilometersPerHour + " km/h = " + milesPerHour + " mi/h");
        }
    }
}
