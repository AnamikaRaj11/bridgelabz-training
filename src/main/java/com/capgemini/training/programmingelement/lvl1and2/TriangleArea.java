package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Area of a triangle in square centimeters and inches.
 *
 * @author Anamika Raj
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double HALF = 0.5;
        final double CENTIMETERS_PER_INCH = 2.54;

        // Read the triangle's dimensions in centimeters.
        System.out.print("Enter the base in cm: ");
        double base = input.nextDouble();
        System.out.print("Enter the height in cm: ");
        double height = input.nextDouble();

        double areaCm = HALF * base * height;
        double squareCmPerSquareInch = CENTIMETERS_PER_INCH
            * CENTIMETERS_PER_INCH;
        double areaInches = areaCm / squareCmPerSquareInch;

        System.out.printf("Triangle area is %.2f square centimeters "
            + "and %.2f square inches%n", areaCm, areaInches);
        input.close();
    }
}
