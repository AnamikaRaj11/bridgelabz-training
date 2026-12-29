package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the perimeter of a rectangle.
 *
 * @author Anamika Raj
 */
public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int PAIR_COUNT = 2;

        System.out.print("Enter the length of the rectangle: ");
        double length = input.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        double width = input.nextDouble();

        // A rectangle has two sides of each length.
        double perimeter = PAIR_COUNT * (length + width);
        System.out.println("Perimeter of the rectangle = " + perimeter);

        input.close();
    }
}
