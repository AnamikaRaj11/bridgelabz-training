package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert height to feet and inches.
 *
 * @author Anamika Raj
 */
public class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double CENTIMETERS_PER_INCH = 2.54;
        final int INCHES_PER_FOOT = 12;

        // Cast to int to obtain whole feet.
        System.out.print("Enter your height in centimeters: ");
        double height = input.nextDouble();
        double totalInches = height / CENTIMETERS_PER_INCH;
        int feet = (int) (totalInches / INCHES_PER_FOOT);
        double inches = totalInches - feet * INCHES_PER_FOOT;
        System.out.printf("Your Height in cm is %.2f while in feet "
            + "is %d and inches is %.2f%n", height, feet, inches);
        input.close();
    }
}
