package modules.conditionals.expresions.exercises;

/**
 * Class: TeenNumberChecker
 * Author: IngAamira
 *
 * Description:
 *     This class defines methods to determine whether given integers fall within
 *     the "teen" range (13–19 inclusive).
 *
 * Functionality:
 *     - A number is considered "teen" if it lies between 13 and 19 (inclusive).
 *     - The class provides two methods:
 *
 *       1. hasTeen(int a, int b, int c):
 *          Checks if any of the three numbers is a teen.
 *
 *       2. isTeen(int number):
 *          Checks if a single number is a teen.
 *
 * Examples:
 *     hasTeen(9, 99, 19);   → true  (19 is a teen)
 *     hasTeen(23, 15, 42);  → true  (15 is a teen)
 *     hasTeen(22, 23, 34);  → false (none are teens)
 *     isTeen(9);            → false
 *     isTeen(13);           → true
 *
 * Notes:
 *     - Both methods are declared as public static for direct invocation.
 *     - The implementation reuses logic efficiently through the helper method isTeen().
 *
 * Review Summary:
 *     Excellent modularity using helper method
 *     Correct range checking logic
 *     Code is clean, readable, and efficient
 *     Meets all functional and formatting requirements
 */
public class TeenNumberChecker {

    public static void main(String[] args) {
        System.out.println(hasTeen(9, 99, 19));   // true
        System.out.println(hasTeen(23, 15, 42));  // true
        System.out.println(hasTeen(22, 23, 34));  // false

        System.out.println(isTeen(9));   // false
        System.out.println(isTeen(13));  // true
    }

    /**
     * Determines whether any of the three provided integers
     * is within the teen range (13–19 inclusive).
     *
     * @param a first integer
     * @param b second integer
     * @param c third integer
     * @return true if any parameter is a teen; false otherwise
     */
    public static boolean hasTeen(int a, int b, int c) {
        return isTeen(a) || isTeen(b) || isTeen(c);
    }

    /**
     * Checks if a single integer is within the teen range (13–19 inclusive).
     *
     * @param number integer to evaluate
     * @return true if number is between 13 and 19 inclusive; false otherwise
     */
    public static boolean isTeen(int number) {
        return number >= 13 && number <= 19;
    }
}
