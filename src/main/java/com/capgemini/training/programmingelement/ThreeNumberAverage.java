package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the average of three numbers.
 *
 * @author Anamika Raj
 */
public class ThreeNumberAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int NUMBER_COUNT = 3;

        System.out.print("Enter the first number: ");
        double first = input.nextDouble();
        System.out.print("Enter the second number: ");
        double second = input.nextDouble();
        System.out.print("Enter the third number: ");
        double third = input.nextDouble();

        // Divide the total by the number of values.
        double total = first + second + third;
        double average = total / NUMBER_COUNT;
        System.out.println("Average = " + average);
        input.close();

    }
}
