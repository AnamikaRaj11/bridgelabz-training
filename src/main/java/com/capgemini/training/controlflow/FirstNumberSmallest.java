package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * First Number Smallest.
 * Level 1, question 2.
 *
 * @author Anamika Raj
 */
public class FirstNumberSmallest {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the three numbers.
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Test whether the first is no greater than either other number.
        boolean smallest = number1 <= number2 && number1 <= number3;

        // Display the result.
        System.out.println("Is the first number the smallest? "
                + smallest);

        // Close the input stream.
        input.close();
    }
}
