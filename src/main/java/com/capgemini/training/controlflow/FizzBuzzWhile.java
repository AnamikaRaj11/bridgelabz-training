package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Fizz Buzz While.
 * Level 2, question 5.
 *
 * @author Anamika Raj
 */
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the limit and define the two divisors.
        int number = input.nextInt();
        final int FIZZ_DIVISOR = 3, BUZZ_DIVISOR = 5;

        // Only positive integers are valid limits.
        if (number > 0) {
            // Iterate through the requested range.
            long counter = 1;
            while (counter <= number) {
                // Evaluate both divisibility conditions.
                boolean fizz = counter % FIZZ_DIVISOR == 0;
                boolean buzz = counter % BUZZ_DIVISOR == 0;

                // Test both conditions before individual conditions.
                if (fizz && buzz) {
                    System.out.println("FizzBuzz");
                } else if (fizz) {
                    System.out.println("Fizz");
                } else if (buzz) {
                    System.out.println("Buzz");
                } else {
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
