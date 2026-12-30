package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Natural Sum While.
 * Level 1, question 12.
 *
 * @author Anamika Raj
 */
public class NaturalSumWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the natural number and prepare the sum.
        int number = input.nextInt();
        final int DIVISOR = 2;

        // Validate before starting either calculation.
        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / DIVISOR;
            long loopSum = 0;
            long counter = 1;

            // Accumulate each natural number using while.
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Compare both answers.
            boolean equal = loopSum == formulaSum;
            System.out.println("Formula sum = " + formulaSum);
            System.out.println("While loop sum = " + loopSum);
            System.out.println("Both results match: " + equal);
        } else {
            System.out.println("Not a natural number");
        }

        // Close the input stream.
        input.close();
    }
}
