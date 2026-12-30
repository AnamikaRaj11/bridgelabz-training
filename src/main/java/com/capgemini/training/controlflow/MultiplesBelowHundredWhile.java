package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Multiples Below Hundred While.
 * Level 2, question 13.
 *
 * @author Anamika Raj
 */
public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and define the exclusive upper limit.
        int number = input.nextInt();
        final int UPPER_LIMIT = 100;

        // Validate the range before using the remainder operator.
        if (number > 0 && number < UPPER_LIMIT) {
            // Search backward to find the actual multiples below 100.
            int counter = UPPER_LIMIT - 1;
            while (counter >= number) {
                // Print the candidate when it is divisible by the input.
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Enter an integer from 1 to 99");
        }

        // Close the input stream.
        input.close();
    }
}
