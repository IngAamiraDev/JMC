package modules.conditionals.looping.exercises;

/*
Calculating The Sum Of All Even Digits In An Integer

Write a method named getEvenDigitSum with one parameter of type int called number.
The method should return the sum of the even digits within the number.
If the number is negative, the method should return -1 to indicate an invalid value.

EXAMPLE INPUT/OUTPUT:

getEvenDigitSum(123456789); → should return 20 since 2 + 4 + 6 + 8 = 20
getEvenDigitSum(252); → should return 4 since 2 + 2 = 4
getEvenDigitSum(-22); → should return -1 since the number is negative

NOTE: The method getEvenDigitSum ​should be defined as public static like we have been doing so far in the course.
 */
public class EvenDigitSum {

    public static void main(String[] args) {

        // Demonstration of getEvenDigitSum() results
        System.out.println(getEvenDigitSum(123456789)); // Expected: 20
        System.out.println(getEvenDigitSum(252));        // Expected: 4
        System.out.println(getEvenDigitSum(-22));        // Expected: -1
    }

    /**
     * Calculates the sum of all even digits in a non-negative integer.
     * Returns -1 if the input number is negative.
     *
     * @param number the integer whose even digits are to be summed
     * @return the sum of all even digits in the number,
     *         or -1 if the input number is negative
     */
    public static int getEvenDigitSum(int number) {

        // Return -1 for invalid (negative) input
        if (number < 0) {
            return -1;
        }

        int sum = 0;

        // Extract and evaluate each digit
        while (number > 0) {
            int digit = number % 10;

            // Add digit to sum if it is even
            if (digit % 2 == 0) {
                sum += digit;
            }

            // Remove the processed digit
            number /= 10;
        }

        return sum;
    }
}
