package com.capgemini.training.programmingelement;

/**
 * Convert 10.8 kilometers to miles.
 *
 * @author Anamika Raj
 */
public class FixedDistanceConversion {
    public static void main(String[] args) {
        // Use the worksheet's approximation: 1 mile = 1.6 km.
        double kilometers = 10.8;
        final double KILOMETERS_PER_MILE = 1.6;
        double miles = kilometers / KILOMETERS_PER_MILE;

        System.out.printf("The distance %.1f km in miles is %.3f%n",
            kilometers, miles);
    }
}
