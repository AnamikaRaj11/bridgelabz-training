package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Sum Until Zero.
 * Level 1, question 10.
 *
 * @author Anamika Raj
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Start the running total and read the first value.
        double total = 0.0;
        final double STOP_VALUE = 0.0;
        double number = input.nextDouble();

        // Continue adding until the sentinel value is entered.
        while (number != STOP_VALUE) {
            total += number;
            number = input.nextDouble();
        }

        // Print the accumulated total.
        System.out.println("Total = " + total);

        // Close the input stream.
        input.close();
    }
}
