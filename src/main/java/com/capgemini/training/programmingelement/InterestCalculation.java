package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate and time.
 *
 * @author Anamika Raj
 */
public class InterestCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PERCENT_DIVISOR = 100.0;

        System.out.print("Enter the principal amount: ");
        double principal = input.nextDouble();
        System.out.print("Enter the annual interest rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter the time in years: ");
        double time = input.nextDouble();

        // Convert the percentage rate while computing simple interest.
        double simpleInterest = principal * rate * time / PERCENT_DIVISOR;
        System.out.println("Simple interest = " + simpleInterest);
        input.close();
    }
}
