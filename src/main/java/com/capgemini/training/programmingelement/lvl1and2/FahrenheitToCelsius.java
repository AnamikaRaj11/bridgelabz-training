package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Convert Fahrenheit to Celsius.
 *
 * @author Anamika Raj
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double SCALE_NUMERATOR = 5.0;
        final double SCALE_DENOMINATOR = 9.0;
        final double OFFSET = 32.0;

        // Subtract the offset before applying the scale.
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();
        double celsiusResult = (fahrenheit - OFFSET) * SCALE_NUMERATOR
            / SCALE_DENOMINATOR;

        System.out.printf("The %.2f Fahrenheit is %.2f Celsius%n",
            fahrenheit, celsiusResult);
        input.close();
    }
}
