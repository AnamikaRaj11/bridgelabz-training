package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Divisibility By Five.
 * Level 1, question 1.
 *
 * @author Anamika Raj
 */
public class DivisibilityByFive {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Store the number and the required divisor.
        int number = input.nextInt();
        final int DIVISOR = 5;

        // A zero remainder means the number is divisible.
        boolean divisible = number % DIVISOR == 0;

        // Display the boolean result.
        System.out.println("Is the number " + number
                + " divisible by 5? " + divisible);

        // Close the input stream.
        input.close();
    }
}
