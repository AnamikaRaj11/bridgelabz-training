package com.capgemini.training.controlflow;

import java.util.Scanner;
import java.math.BigInteger;

/**
 * Factorial For.
 * Level 1, question 15.
 *
 * @author Anamika Raj
 */
public class FactorialFor {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer to evaluate.
        int number = input.nextInt();

        // Factorials require a non-negative integer.
        if (number >= 0) {
            // Use BigInteger so large factorial results are exact.
            BigInteger factorial = BigInteger.ONE;

            // Multiply by each successive integer.
            for (int counter = 1; counter <= number; counter++) {
                factorial = factorial.multiply(BigInteger.valueOf(counter));
            }
            // Display the accumulated product.
            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Enter a non-negative integer");
        }

        // Close the input stream.
        input.close();
    }
}
