package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Body Mass Index.
 * Level 3, question 7.
 *
 * @author Anamika Raj
 */
public class BodyMassIndex {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read weight in kilograms and height in centimeters.
        double weight = input.nextDouble();
        double heightCm = input.nextDouble();
        final double CENTIMETERS_PER_METER = 100.0;
        final double NORMAL_LIMIT = 18.5, OVERWEIGHT_LIMIT = 25.0;
        final double OBESE_LIMIT = 40.0, ROUNDING_SCALE = 10.0;

        // Reject non-positive dimensions.
        if (weight > 0 && heightCm > 0) {
            // Convert height to meters and calculate BMI.
            double height = heightCm / CENTIMETERS_PER_METER;
            double bmi = weight / (height * height);
            double roundedBmi = Math.round(bmi * ROUNDING_SCALE) / ROUNDING_SCALE;
            String status;

            // Use one decimal place to match the worksheet's table.
            if (roundedBmi < NORMAL_LIMIT) {
                status = "Underweight";
            } else if (roundedBmi < OVERWEIGHT_LIMIT) {
                status = "Normal";
            } else if (roundedBmi < OBESE_LIMIT) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            // Display the calculated BMI and table category.
            System.out.printf("BMI = %.1f%n", roundedBmi);
            System.out.println("Status: " + status);
        } else {
            System.out.println("Weight and height must be positive");
        }

        // Close the input stream.
        input.close();
    }
}
