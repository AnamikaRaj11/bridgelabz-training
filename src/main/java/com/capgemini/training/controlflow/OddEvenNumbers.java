package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Odd Even Numbers.
 * Level 1, question 16; Level 2, question 1.
 *
 * @author Anamika Raj
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the natural-number upper limit.
        int number = input.nextInt();
        final int EVEN_DIVISOR = 2;

        // Validate before listing numbers.
        if (number > 0) {
            // Test each number from one through the limit.
            for (long counter = 1; counter <= number; counter++) {
                if (counter % EVEN_DIVISOR == 0) {
                    System.out.println(counter + " is even");
                } else {
                    System.out.println(counter + " is odd");
                }
            }
        } else {
            System.out.println("Not a natural number");
        }

        // Close the input stream.
        input.close();
    }
}
