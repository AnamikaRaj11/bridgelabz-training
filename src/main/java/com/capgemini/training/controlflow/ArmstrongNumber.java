package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Armstrong Number.
 * Level 3, question 5.
 *
 * @author Anamika Raj
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Preserve the input and initialize the digit-cube sum.
        int number = input.nextInt();
        int originalNumber = number;
        final int DECIMAL_BASE = 10;
        long sum = 0;

        // Use the cube-based definition specified in the worksheet.
        while (originalNumber > 0) {
            // Extract the last digit and add its cube.
            int digit = originalNumber % DECIMAL_BASE;
            sum += (long) digit * digit * digit;

            // Remove the digit already processed.
            originalNumber /= DECIMAL_BASE;
        }

        // Compare the original number with the sum of cubes.
        boolean armstrong = number >= 0 && sum == number;
        if (armstrong) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        // Close the input stream.
        input.close();
    }
}
