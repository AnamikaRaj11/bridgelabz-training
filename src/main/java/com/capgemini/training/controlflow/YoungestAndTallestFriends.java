package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Youngest And Tallest Friends.
 * Level 2, question 6.
 *
 * @author Anamika Raj
 */
public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read each friend's age and height in the same order.
        String[] names = {"Amar", "Akbar", "Anthony"};
        int friendCount = names.length;
        int[] ages = new int[friendCount];
        double[] heights = new double[friendCount];

        // Store the inputs for all three friends.
        for (int index = 0; index < friendCount; index++) {
            ages[index] = input.nextInt();
            heights[index] = input.nextDouble();
        }

        // Start with Amar as the current youngest and tallest.
        int youngestAge = ages[0];
        double tallestHeight = heights[0];

        // Locate the minimum age and maximum height.
        for (int index = 1; index < friendCount; index++) {
            if (ages[index] < youngestAge) {
                youngestAge = ages[index];
            }
            if (heights[index] > tallestHeight) {
                tallestHeight = heights[index];
            }
        }

        // Display all friends matching each extreme, including ties.
        for (int index = 0; index < friendCount; index++) {
            if (ages[index] == youngestAge) {
                System.out.println("Youngest: " + names[index]);
            }
            if (heights[index] == tallestHeight) {
                System.out.println("Tallest: " + names[index]);
            }
        }

        // Close the input stream.
        input.close();
    }
}
