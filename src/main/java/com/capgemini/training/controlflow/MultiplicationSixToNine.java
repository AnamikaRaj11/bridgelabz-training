package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Multiplication Six To Nine.
 * Level 1, question 18; Level 2, question 3.
 *
 * @author Anamika Raj
 */
public class MultiplicationSixToNine {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and define the multiplier range.
        int number = input.nextInt();
        final int FIRST_MULTIPLIER = 6, LAST_MULTIPLIER = 9;

        // Print the four requested multiplication results.
        for (int multiplier = FIRST_MULTIPLIER;
                multiplier <= LAST_MULTIPLIER; multiplier++) {
            long product = (long) number * multiplier;
            System.out.println(number + " * " + multiplier
                    + " = " + product);
        }

        // Close the input stream.
        input.close();
    }
}
