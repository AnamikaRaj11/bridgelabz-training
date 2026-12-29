package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert Celsius to Fahrenheit.
 *
 * @author Anamika Raj
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double SCALE_NUMERATOR = 9.0;
        final double SCALE_DENOMINATOR = 5.0;
        final double OFFSET = 32.0;

        // Decimal constants prevent unwanted integer division.
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();
        double fahrenheitResult = celsius * SCALE_NUMERATOR
            / SCALE_DENOMINATOR + OFFSET;

        System.out.printf("The %.2f Celsius is %.2f Fahrenheit%n",
            celsius, fahrenheitResult);
        input.close();
    }
}
