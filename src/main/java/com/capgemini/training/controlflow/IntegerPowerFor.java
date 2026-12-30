package com.capgemini.training.controlflow;

import java.util.Scanner;
import java.math.BigInteger;

/**
 * Integer Power For.
 * Level 2, question 12.
 *
 * @author Anamika Raj
 */
public class IntegerPowerFor {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the base and exponent.
        int number = input.nextInt();
        int power = input.nextInt();

        // Positive base and non-negative exponent are valid here.
        if (number > 0 && power >= 0) {
            // Begin with the multiplicative identity.
            BigInteger result = BigInteger.ONE;
            BigInteger base = BigInteger.valueOf(number);

            // Multiply once for each exponent step.
            for (int counter = 0; counter < power; counter++) {
                result = result.multiply(base);
            }

            // Display the exact power.
            System.out.println("Result = " + result);
        } else {
            System.out.println("Enter a positive base and non-negative power");
        }

        // Close the input stream.
        input.close();
    }
}
