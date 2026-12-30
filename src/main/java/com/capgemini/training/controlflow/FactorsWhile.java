package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Factors While.
 * Level 2, question 8.
 *
 * @author Anamika Raj
 */
public class FactorsWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer to factor.
        int number = input.nextInt();

        // Check whether the input is positive.
        if (number > 0) {
            // List the proper factors, excluding the number itself.
            int counter = 1;
            while (counter < number) {
                // Print a candidate only when the remainder is zero.
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Enter a positive integer");
        }

        // Close the input stream.
        input.close();
    }
}
