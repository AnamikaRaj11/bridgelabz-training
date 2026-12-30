package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Natural Sum For.
 * Level 1, question 13.
 *
 * @author Anamika Raj
 */
public class NaturalSumFor {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and define the formula divisor.
        int number = input.nextInt();
        final int DIVISOR = 2;

        // Proceed only for natural numbers.
        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / DIVISOR;
            long loopSum = 0;

            // Add numbers from one through the input.
            for (long counter = 1; counter <= number; counter++) {
                loopSum += counter;
            }

            // Check whether both methods give the same result.
            boolean equal = formulaSum == loopSum;
            System.out.println("Formula sum = " + formulaSum);
            System.out.println("For loop sum = " + loopSum);
            System.out.println("Both results match: " + equal);
        } else {
            System.out.println("Not a natural number");
        }

        // Close the input stream.
        input.close();
    }
}
