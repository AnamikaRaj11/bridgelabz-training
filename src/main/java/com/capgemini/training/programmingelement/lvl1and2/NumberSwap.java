package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Swap two numbers.
 *
 * @author Anamika Raj
 */
public class NumberSwap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter the second number: ");
        int number2 = input.nextInt();

        // Preserve the first value before overwriting it.
        int temporary = number1;
        number1 = number2;
        number2 = temporary;

        System.out.println("The swapped numbers are "
            + number1 + " and " + number2);
        input.close();
    }
}
