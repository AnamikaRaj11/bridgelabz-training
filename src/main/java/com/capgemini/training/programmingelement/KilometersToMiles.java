package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts kilometers to miles.
 *
 * @author Anamika Raj
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double MILES_PER_KILOMETER = 0.621371;

        System.out.print("Enter the distance in kilometers: ");
        double kilometers = input.nextDouble();

        // Convert using the factor specified in the question.
        double miles = kilometers * MILES_PER_KILOMETER;
        System.out.println("Distance in miles = " + miles);
        input.close();
    }
}
