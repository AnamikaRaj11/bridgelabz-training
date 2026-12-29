package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Side of a square from its perimeter.
 *
 * @author Anamika Raj
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int NUMBER_OF_SIDES = 4;

        // Every side has the same length.
        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();
        double side = perimeter / NUMBER_OF_SIDES;

        System.out.printf("The length of the side is %.2f whose "
            + "perimeter is %.2f%n", side, perimeter);
        input.close();
    }
}
