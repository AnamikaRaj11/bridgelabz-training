package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Number Sign.
 * Level 1, question 6.
 *
 * @author Anamika Raj
 */
public class NumberSign {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the integer and define the comparison boundary.
        int number = input.nextInt();
        final int ZERO = 0;

        // Classify the number on the number line.
        if (number > ZERO) {
            System.out.println("Positive");
        } else if (number < ZERO) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }

        // Close the input stream.
        input.close();
    }
}
