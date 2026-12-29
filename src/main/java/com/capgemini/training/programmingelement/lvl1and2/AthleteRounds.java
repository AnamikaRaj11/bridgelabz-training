package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Rounds in a triangular park.
 *
 * @author Anamika Raj
 */
public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double TARGET_KILOMETERS = 5.0;
        final double METERS_PER_KILOMETER = 1000.0;
        // Enter the three positive side lengths in meters.
        System.out.print("Enter side 1 in meters: ");
        double side1 = input.nextDouble();
        System.out.print("Enter side 2 in meters: ");
        double side2 = input.nextDouble();
        System.out.print("Enter side 3 in meters: ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double targetDistance = TARGET_KILOMETERS * METERS_PER_KILOMETER;
        double rounds = targetDistance / perimeter;
        long completeRounds = (long) Math.ceil(rounds);

        System.out.printf("The total number of rounds the athlete "
            + "will run is %.2f to complete %.0f km%n",
            rounds, TARGET_KILOMETERS);
        System.out.println("Whole rounds needed: " + completeRounds);
        input.close();
    }
}
