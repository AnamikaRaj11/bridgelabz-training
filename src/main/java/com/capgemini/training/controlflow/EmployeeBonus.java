package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Employee Bonus.
 * Level 1, question 17; Level 2, question 2.
 *
 * @author Anamika Raj
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read salary and completed years of service.
        double salary = input.nextDouble();
        int years = input.nextInt();
        final int REQUIRED_YEARS = 5;
        final double BONUS_RATE = 0.05;
        double bonus = 0.0;

        // Award the bonus only after more than five years.
        if (years > REQUIRED_YEARS) {
            bonus = salary * BONUS_RATE;
        }

        // Display the bonus amount.
        System.out.printf("Bonus amount = %.2f%n", bonus);

        // Close the input stream.
        input.close();
    }
}
