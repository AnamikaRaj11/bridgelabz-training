package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Prime Number Check.
 * Level 3, question 4.
 *
 * @author Anamika Raj
 */
public class PrimeNumberCheck {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the number and initialize the boolean result.
        int number = input.nextInt();
        final int SMALLEST_PRIME = 2;
        boolean isPrime = number >= SMALLEST_PRIME;

        // Check divisors starting at two, stopping before the number itself.
        if (isPrime) {
            for (int divisor = SMALLEST_PRIME; divisor < number; divisor++) {
                // Any other exact divisor makes the number composite.
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Report the boolean result.
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        // Close the input stream.
        input.close();
    }
}
