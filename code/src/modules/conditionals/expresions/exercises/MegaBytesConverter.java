package modules.conditionals.expresions.exercises;

/**
 * Class: MegaBytesConverter
 * Author: IngAamira
 * Description:
 *     Implements an accurate converter from kilobytes (KB) to megabytes (MB)
 *     and remaining kilobytes using integer arithmetic.
 *
 * Problem Summary:
 *     Write a method printMegaBytesAndKiloBytes that receives a number of kilobytes,
 *     calculates how many full megabytes and leftover kilobytes it represents,
 *     and prints the result in a specific formatted string.
 *
 * Conversion Rule:
 *     1 MB = 1024 KB
 *
 * Requirements:
 *     - If the input is negative, print "Invalid Value".
 *     - Otherwise, print the conversion as:
 *       "<kiloBytes> KB = <megaBytes> MB and <remainingKiloBytes> KB"
 *
 * Examples:
 *     printMegaBytesAndKiloBytes(2500) → 2500 KB = 2 MB and 452 KB
 *     printMegaBytesAndKiloBytes(-1024) → Invalid Value
 *     printMegaBytesAndKiloBytes(5000) → 5000 KB = 4 MB and 904 KB
 *
 * Notes:
 *     - The method must be public static as required.
 *     - Avoid extra spaces in printed messages.
 */

public class MegaBytesConverter {

    public static void main(String[] args) {
        // === Test Cases ===
        printMegaBytesAndKiloBytes(2500);   // Output: 2500 KB = 2 MB and 452 KB
        printMegaBytesAndKiloBytes(-1024);  // Output: Invalid Value
        printMegaBytesAndKiloBytes(5000);   // Output: 5000 KB = 4 MB and 904 KB
    }

    /**
     * Method: printMegaBytesAndKiloBytes
     * Description:
     *     Converts kilobytes into megabytes and remaining kilobytes.
     *     Prints the formatted result or an error message for invalid input.
     *
     * @param kiloBytes the size in kilobytes to be converted
     */
    public static void printMegaBytesAndKiloBytes(int kiloBytes) {
        // Validate input: negative values are not allowed
        if (kiloBytes < 0) {
            System.out.println("Invalid Value");
        } else {
            // Perform integer division and remainder operation
            int megaBytes = kiloBytes / 1024;
            int remainingKiloBytes = kiloBytes % 1024;

            // Output formatted result without extra spaces
            System.out.println(kiloBytes + " KB = " + megaBytes + " MB and " + remainingKiloBytes + " KB");
        }
    }
}

/*
 * === REVIEW SUMMARY ===
 * Accurately implements integer division and remainder for conversions.
 * Properly validates negative input before calculations.
 * Produces output exactly matching required format.
 * Reinforces integer arithmetic, remainder operator (%), and conditionals.
 *
 * Key Learning Points:
 * 1. Integer division (/) truncates fractional results — ideal for MB calculation.
 * 2. Modulus operator (%) retrieves leftover KB after division.
 * 3. Input validation prevents invalid computations.
 * 4. Proper string formatting ensures clarity and correctness in output.
 */
