package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Factors For.
 * Level 2, question 7.
 *
 * @author Anamika Raj
 */
public class FactorsFor {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer to factor.
        int number = input.nextInt();

        // Check whether the input is positive.
        if (number > 0) {
            // List the proper factors, excluding the number itself.
            for (int counter = 1; counter < number; counter++) {
                // Print a candidate only when the remainder is zero.
                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }
        } else {
            System.out.println("Enter a positive integer");
        }

        // Close the input stream.
        input.close();
    }
}
