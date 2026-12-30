package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Greatest Factor While.
 * Level 2, question 10.
 *
 * @author Anamika Raj
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and initialize the factor.
        int number = input.nextInt();
        int greatestFactor = 1;

        // A number greater than one has at least one proper factor.
        if (number > 1) {
            // Search backward from the largest possible proper factor.
            int counter = number - 1;
            while (counter >= 1) {
                // The first exact divisor is the greatest one.
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            // Print the factor found by the loop.
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("No positive proper factor");
        }

        // Close the input stream.
        input.close();
    }
}
