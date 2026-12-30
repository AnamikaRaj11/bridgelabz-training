package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Rocket Countdown While.
 * Level 1, question 8.
 *
 * @author Anamika Raj
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the countdown starting value.
        int counter = input.nextInt();
        final int LAST_COUNT = 1;

        // Print every count down to one using a while loop.
        while (counter >= LAST_COUNT) {
            System.out.println(counter);
            counter--;
        }

        // Close the input stream.
        input.close();
    }
}
