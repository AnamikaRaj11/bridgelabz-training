package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Leap Year Logical.
 * Level 3, question 2.
 *
 * @author Anamika Raj
 */
public class LeapYearLogical {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the year and declare the calendar constants.
        int year = input.nextInt();
        final int FIRST_GREGORIAN_YEAR = 1582;
        final int NORMAL_CYCLE = 4, CENTURY = 100, FULL_CYCLE = 400;

        // Guard the supported range before testing the leap-year rule.
        if (year < FIRST_GREGORIAN_YEAR) {
            System.out.println("Enter a year from 1582 onward");
            input.close();
            return;
        }

        // Use a single logical condition for the leap-year decision.
        if (year % NORMAL_CYCLE == 0
                && (year % CENTURY != 0 || year % FULL_CYCLE == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close the input stream.
        input.close();
    }
}
