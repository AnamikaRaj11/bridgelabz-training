package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Voting Eligibility.
 * Level 1, question 5.
 *
 * @author Anamika Raj
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read age and store the minimum voting age.
        int age = input.nextInt();
        final int MINIMUM_AGE = 18;

        // Compare age with the voting requirement.
        if (age >= MINIMUM_AGE) {
            System.out.println("The person's age is " + age
                    + " and can vote.");
        } else {
            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        }

        // Close the input stream.
        input.close();
    }
}
