package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Largest Of Three.
 * Level 1, question 3.
 *
 * @author Anamika Raj
 */
public class LargestOfThree {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the three values to compare.
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Compare each number with both remaining numbers.
        boolean firstLargest = number1 >= number2 && number1 >= number3;
        boolean secondLargest = number2 >= number1 && number2 >= number3;
        boolean thirdLargest = number3 >= number1 && number3 >= number2;

        // Print all three boolean answers.
        System.out.println("Is the first number the largest? " + firstLargest);
        System.out.println("Is the second number the largest? " + secondLargest);
        System.out.println("Is the third number the largest? " + thirdLargest);

        // Close the input stream.
        input.close();
    }
}
