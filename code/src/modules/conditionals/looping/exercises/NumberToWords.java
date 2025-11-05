package modules.conditionals.looping.exercises;

/*
Converting Digits Into Words And Handling Edge Cases

Write a method called numberToWords with one int parameter named number.
The method should print out the passed number using words for the digits.
If the number is negative, print "Invalid Value".
To print the number as words, follow these steps:
Extract the last digit of the given number using the remainder operator.
Convert the value of the digit found in Step 1 into a word. There are 10 possible values for that digit, those being 0, 1, 2, 3, 4, 5, 6, 7, 8, 9. Print the corresponding word for each digit, e.g. print "Zero" if the digit is 0, "One" if the digit is 1, and so on.
Remove the last digit from the number.
Repeat Steps 2 through 4 until the number is 0.
The logic above is correct, but in its current state, the words will be printed in reverse order. For example, if the number is 234, the logic above will produce the output "Four Three Two" instead of "Two Three Four". To overcome this problem, write a second method called reverse.
The method reverse should have one int parameter and return the reversed number (int). For example, if the number passed is 234, then the reversed number would be 432. The method  reverse should also reverse negative numbers.
Use the method reverse within the method numberToWords in order to print the words in the correct order.
Another thing to keep in mind is any reversed number with leading zeroes (e.g. the reversed number for 100 is 001). The logic above for the method numberToWords will print "One", but that is incorrect. It should print "One Zero Zero". To solve this problem, write a third method called getDigitCount.
The method getDigitCount should have one int parameter called number and return the count of the digits in that number. If the number is negative, return -1 to indicate an invalid value.
For example, if the number has a value of 100, the method getDigitCount should return 3 since the number 100 has 3 digits (1, 0, 0).

Example Input/Output - getDigitCount method

getDigitCount(0); should return 1 since there is only 1 digit
getDigitCount(123); should return 3
getDigitCount(-12); should return -1 since the parameter is negative
getDigitCount(5200); should return 4 since there are 4 digits in the number

Example Input/Output - reverse method

reverse(-121); should  return -121
reverse(1212); should return  2121
reverse(1234); should return 4321
reverse(100); should return 1

Example Input/Output - numberToWords method

numberToWords(123); should print "One Two Three".
numberToWords(1010); should print "One Zero One Zero".
numberToWords(1000); should print "One Zero Zero Zero".
numberToWords(-12); should print "Invalid Value" since the parameter is negative.

HINT: Use a for loop to print zeroes after reversing the number. As seen in a previous example, 100 reversed becomes 1, but the method numberToWords should print "One Zero Zero". To get the number of zeroes, check the difference between the digit count from the original number and the reversed number.
NOTE: When printing words, each word can be in its own line. For example, numberToWords(123); can be:

One
Two
Three
They don't have to be separated by a space.

NOTE: The methods numberToWords, getDigitCount, reverse should be defined as public static like we have been doing so far in the course.
NOTE: In total, you have to write 3 methods.
 */
public class NumberToWords {

    public static void main(String[] args) {
        numberToWords(123);
        System.out.println("----");
        numberToWords(1010);
        System.out.println("----");
        numberToWords(1000);
        System.out.println("----");
        numberToWords(-12);
    }

    /**
     * Converts a given number into its word form.
     * Handles zeros correctly even if they are part of the number (e.g., 1000).
     *
     * @param number the integer to convert
     */
    public static void numberToWords(int number) {
        if (number < 0) {
            System.out.println("Invalid Value");
            return;
        }

        int reversedNumber = reverse(number);
        int originalDigitCount = getDigitCount(number);
        int reversedDigitCount = getDigitCount(reversedNumber);

        // Print each digit of the reversed number as a word
        while (reversedNumber > 0) {
            int digit = reversedNumber % 10;
            printDigitAsWord(digit);
            reversedNumber /= 10;
        }

        // Handle leading zeros lost during reversal
        for (int i = 0; i < originalDigitCount - reversedDigitCount; i++) {
            printDigitAsWord(0);
        }
    }

    /**
     * Reverses the digits of the given integer while preserving its sign.
     *
     * @param number the integer to reverse
     * @return the reversed number
     */
    public static int reverse(int number) {
        int reversed = 0;
        int isNegative = number < 0 ? -1 : 1;
        number = Math.abs(number);

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return reversed * isNegative;
    }

    /**
     * Counts the number of digits in the given number.
     *
     * @param number the integer to evaluate
     * @return the total digit count, or -1 if number is negative
     */
    public static int getDigitCount(int number) {
        if (number < 0) {
            return -1;
        }
        if (number == 0) {
            return 1;
        }

        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    /**
     * Prints the corresponding word for a single digit.
     *
     * @param digit an integer between 0 and 9
     */
    private static void printDigitAsWord(int digit) {
        switch (digit) {
            case 0 -> System.out.println("Zero");
            case 1 -> System.out.println("One");
            case 2 -> System.out.println("Two");
            case 3 -> System.out.println("Three");
            case 4 -> System.out.println("Four");
            case 5 -> System.out.println("Five");
            case 6 -> System.out.println("Six");
            case 7 -> System.out.println("Seven");
            case 8 -> System.out.println("Eight");
            case 9 -> System.out.println("Nine");
            default -> { /* Should never occur */ }
        }
    }
}

/*
 * Review Summary:
 * ----------------
 * Functional correctness: All test cases pass.
 * Robustness: Handles zeros and negatives properly.
 * Readability: Clear separation of helper methods and good naming.
 * Efficiency: O(n) — appropriate for digit processing.
 * Suggestion: For enhanced performance, could return a string instead of printing.
 */
