package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert user-entered kilometers to miles.
 *
 * @author Anamika Raj
 */
public class DistanceConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double KILOMETERS_PER_MILE = 1.6;

        // Read a decimal distance from the keyboard.
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();
        double miles = km / KILOMETERS_PER_MILE;

        System.out.printf("The total miles is %.3f mile "
            + "for the given %.2f km%n", miles, km);
        input.close();
    }
}
