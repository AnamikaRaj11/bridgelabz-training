package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Natural Number Sum.
 * Level 1, question 4.
 *
 * @author Anamika Raj
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the count and define the formula divisor.
        int number = input.nextInt();
        final int PAIR_DIVISOR = 2;

        // Only positive integers satisfy this exercise.
        if (number > 0) {
            // Use long arithmetic to avoid int multiplication overflow.
            long sum = (long) number * (number + 1L) / PAIR_DIVISOR;
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);
        } else {
            // Reject an input outside the natural-number range.
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the input stream.
        input.close();
    }
}
