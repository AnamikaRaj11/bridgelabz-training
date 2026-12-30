package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Rocket Countdown For.
 * Level 1, question 9.
 *
 * @author Anamika Raj
 */
public class RocketCountdownFor {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Get the start of the countdown.
        int counter = input.nextInt();
        final int LAST_COUNT = 1;

        // Count down using the for loop.
        for (int count = counter; count >= LAST_COUNT; count--) {
            System.out.println(count);
        }

        // Close the input stream.
        input.close();
    }
}
