package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert pounds to kilograms.
 *
 * @author Anamika Raj
 */
public class WeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // The standard approximate conversion is 1 kg = 2.2 pounds.
        final double POUNDS_PER_KILOGRAM = 2.2;
        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();
        double weightInKg = weight / POUNDS_PER_KILOGRAM;

        System.out.printf("The weight of the person in pound is "
            + "%.2f and in kg is %.2f%n", weight, weightInKg);
        input.close();
    }
}
