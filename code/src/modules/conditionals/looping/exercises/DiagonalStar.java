package modules.conditionals.looping.exercises;

/*
Constructing A Diagonal Star Pattern With Loops

Write a method named printSquareStar with one parameter of type int named number.
If number is < 5, the method should print "Invalid Value".
The method should print diagonals to generate a rectangular pattern composed of stars (*). This should be accomplished by using loops (see examples below).

EXAMPLE INPUT/OUTPUT:

EXAMPLE 1

printSquareStar(5); should print the following:

→ NOTE: For text in Code Blocks below, use code icon {...}  on Udemy

*****
** **
* * *
** **
*****

Explanation:

*****   5 stars
** **   2 stars space 2 stars
* * *   1 star space 1 star space 1 star
** **   2 stars space 2 stars
*****   5 stars


EXAMPLE 2

printSquareStar(8); should print the following:

********
**    **
* *  * *
*  **  *
*  **  *
* *  * *
**    **
********

The patterns above consist of a number of rows and columns (where number is the number of rows to print). For each row or column, stars are printed based on four conditions (Read them carefully):
In the first or last row
In the first or last column
When the row number equals the column number
When the column number equals rowCount - currentRow + 1 (where currentRow is current row number)

HINT: Use a nested loop (a loop inside of a loop).
HINT: To print on the same line, use the print method instead of println, e.g. System.out.print(" "); prints a space and does not "move" to another line.
HINT: To "move" to another line, you can use an empty println call, e.g. System.out.println(); .
NOTE: The method printSquareStar ​should be defined as public static like we have been doing so far in the course.
 */

public class DiagonalStar {

    /**
     * Main method used for testing the printSquareStar method.
     * Demonstrates the pattern for different input values.
     */
    public static void main(String[] args) {
        printSquareStar(5);
        System.out.println();
        printSquareStar(8);
        System.out.println();
        printSquareStar(3);
        System.out.println();
        printSquareStar(15);
    }

    /**
     * Prints a square pattern of stars based on the given number.
     *
     * @param number The size of the square to be printed.
     *               Must be 5 or greater to print a valid pattern.
     *               Otherwise, prints "Invalid Value".
     */
    public static void printSquareStar(int number) {
        // Check if the input number is valid (must be at least 5)
        if (number < 5) {
            System.out.println("Invalid Value");
            return;
        }

        // Loop through each row
        for (int row = 0; row < number; row++) {
            // Loop through each column within the current row
            for (int col = 0; col < number; col++) {

                // Print star (*) when one of the following conditions is true:
                // 1. The current position is on the border (top, bottom, left, right)
                // 2. The current position is on the main diagonal (row == col)
                // 3. The current position is on the secondary diagonal (col == number - 1 - row)
                if (row == 0 || row == number - 1 || col == 0 || col == number - 1 || row == col || col == (number - 1 - row)) {
                    System.out.print("*");
                } else {
                    // Otherwise, print a blank space
                    System.out.print(" ");
                }
            }
            // Move to the next line after finishing one row
            System.out.println();
        }
    }
}
