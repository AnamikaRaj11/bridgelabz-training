package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Harshad Number.
 * Level 3, question 8.
 *
 * @author Anamika Raj
 */
public class HarshadNumber {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and initialize a working copy and sum.
        int number = input.nextInt();
        int remaining = number;
        final int DECIMAL_BASE = 10;
        int sum = 0;

        // Sum the digits of a positive integer.
        while (remaining > 0) {
            int digit = remaining % DECIMAL_BASE;
            sum += digit;
            remaining /= DECIMAL_BASE;
        }

        // Check the divisor is nonzero before testing divisibility.
        boolean harshad = number > 0 && sum != 0 && number % sum == 0;
        if (harshad) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }

        // Close the input stream.
        input.close();
    }
}
