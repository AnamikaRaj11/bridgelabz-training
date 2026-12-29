package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates a base raised to an exponent without loops or conditionals.
 *
 * @author Anamika Raj
 */
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base: ");
        double base = input.nextDouble();
        System.out.print("Enter the exponent: ");
        double exponent = input.nextDouble();

        // Math.pow calculates the power without loops or conditions.
        double power = Math.pow(base, exponent);
        System.out.println("Result = " + power);
        input.close();
    }
}
