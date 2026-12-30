package com.capgemini.training.controlflow;

import java.util.Scanner;
import java.math.BigInteger;

/**
 * Factorial While.
 * Level 1, question 14.
 *
 * @author Anamika Raj
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer to evaluate.
        int number = input.nextInt();

        // Factorials require a non-negative integer.
        if (number >= 0) {
            // Use BigInteger so large factorial results are exact.
            BigInteger factorial = BigInteger.ONE;

            int counter = 1;
            // Multiply by each successive integer.
            while (counter <= number) {
                factorial = factorial.multiply(BigInteger.valueOf(counter));
                counter++;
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
