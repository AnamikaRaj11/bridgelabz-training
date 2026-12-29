package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculate simple interest.
 *
 * @author Anamika Raj
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PERCENT_FACTOR = 100.0;

        // Enter annual interest percentage and time in years.
        System.out.print("Enter principal in INR: ");
        double principal = input.nextDouble();
        System.out.print("Enter annual rate of interest: ");
        double rate = input.nextDouble();
        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        double simpleInterest = principal * rate * time / PERCENT_FACTOR;

        System.out.printf("The Simple Interest is %.2f for Principal "
            + "%.2f, Rate of Interest %.2f%% and Time %.2f years%n",
            simpleInterest, principal, rate, time);
        input.close();
    }
}
