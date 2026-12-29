package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert feet to yards and miles.
 *
 * @author Anamika Raj
 */
public class FeetConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double FEET_PER_YARD = 3.0;
        final double YARDS_PER_MILE = 1760.0;

        // Convert feet to yards before converting to miles.
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        double distanceInYards = distanceInFeet / FEET_PER_YARD;
        double distanceInMiles = distanceInYards / YARDS_PER_MILE;

        System.out.printf("%.2f feet is %.3f yards and %.6f miles%n",
            distanceInFeet, distanceInYards, distanceInMiles);
        input.close();
    }
}
