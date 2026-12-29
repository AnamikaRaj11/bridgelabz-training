package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Quotient and remainder.
 *
 * @author Anamika Raj
 */
public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // The divisor must be nonzero.
        System.out.print("Enter the first integer: ");
        int number1 = input.nextInt();
        System.out.print("Enter the second integer (nonzero): ");
        int number2 = input.nextInt();

        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.printf("The Quotient is %d and Remainder is %d "
            + "of two numbers %d and %d%n",
            quotient, remainder, number1, number2);
        input.close();
    }
}
