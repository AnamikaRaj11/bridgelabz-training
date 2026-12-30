package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Digit Counter.
 * Level 3, question 6.
 *
 * @author Anamika Raj
 */
public class DigitCounter {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read an integer and initialize the count.
        int number = input.nextInt();
        final int DECIMAL_BASE = 10;
        int count = 0;

        // Zero contains one digit.
        if (number == 0) {
            count = 1;
        } else {
            // Repeatedly divide by ten to remove the last digit.
            while (number != 0) {
                number /= DECIMAL_BASE;
                count++;
            }
        }

        // Display the count without including a minus sign.
        System.out.println("Number of digits = " + count);

        // Close the input stream.
        input.close();
    }
}
