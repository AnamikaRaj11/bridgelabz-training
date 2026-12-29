package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a Celsius temperature to Fahrenheit.
 *
 * @author Anamika Raj
 */
public class CelsiusConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double SCALE_NUMERATOR = 9.0;

        final double SCALE_DENOMINATOR = 5.0;
        final double OFFSET = 32.0;

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Use decimal arithmetic for the temperature conversion.
        double fahrenheit = celsius * SCALE_NUMERATOR
            / SCALE_DENOMINATOR + OFFSET;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
        input.close();
    }
}
