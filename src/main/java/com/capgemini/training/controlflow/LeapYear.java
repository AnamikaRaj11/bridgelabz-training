package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Leap Year.
 * Level 3, question 1.
 *
 * @author Anamika Raj
 */
public class LeapYear {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the year and define the Gregorian calendar rules.
        int year = input.nextInt();
        final int FIRST_GREGORIAN_YEAR = 1582;
        final int NORMAL_CYCLE = 4, CENTURY = 100, FULL_CYCLE = 400;
        boolean leapYear = false;

        // Reject years before the Gregorian calendar.
        if (year < FIRST_GREGORIAN_YEAR) {
            System.out.println("Enter a year from 1582 onward");
        } else {
            // Check divisibility in order using multiple conditionals.
            if (year % FULL_CYCLE == 0) {
                leapYear = true;
            } else if (year % CENTURY == 0) {
                leapYear = false;
            } else if (year % NORMAL_CYCLE == 0) {
                leapYear = true;
            } else {
                leapYear = false;
            }

            // Print the result of the nested if-else checks.
            if (leapYear) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        }

        // Close the input stream.
        input.close();
    }
}
