package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sum Until Non Positive.
 * Level 1, question 11.
 *
 * @author Anamika Raj
 */
public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Initialize the running total and stopping boundary.
        double total = 0.0;
        final double STOP_VALUE = 0.0;

        // Keep reading until a zero or negative value terminates the loop.
        while (true) {
            double number = input.nextDouble();

            // Stop before adding the sentinel value.
            if (number <= STOP_VALUE) {
                break;
            }
            total += number;
        }

        // Report the sum of the accepted entries.
        System.out.println("Total = " + total);

        // Close the input stream.
        input.close();
    }
}
