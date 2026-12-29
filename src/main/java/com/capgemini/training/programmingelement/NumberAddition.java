package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Reads two numbers and calculates their sum.
 *
 * @author Anamika Raj
 */
public class NumberAddition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double firstNumber = input.nextDouble();
        System.out.print("Enter the second number: ");
        double secondNumber = input.nextDouble();

        // Add the two values entered by the user.
        double sum = firstNumber + secondNumber;
        System.out.println("Sum = " + sum);
        input.close();
    }
}
