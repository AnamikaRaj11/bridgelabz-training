package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Abundant Number.
 * Level 3, question 9.
 *
 * @author Anamika Raj
 */
public class AbundantNumber {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer and initialize the sum of proper divisors.
        int number = input.nextInt();
        long sum = 0;

        // Test each positive divisor smaller than the number.
        for (int divisor = 1; divisor < number; divisor++) {
            // Add the divisor only if there is no remainder.
            if (number % divisor == 0) {
                sum += divisor;
            }
        }

        // An abundant number has a greater sum of proper divisors.
        boolean abundant = number > 0 && sum > number;
        if (abundant) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }

        // Close the input stream.
        input.close();
    }
}
