package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a circle.
 *
 * @author Anamika Raj
 */
public class CircleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PI = Math.PI;

        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();

        // Calculate the area using the square of the radius.
        double radiusSquared = radius * radius;
        double area = PI * radiusSquared;
        System.out.println("Area of the circle = " + area);
        input.close();
    }
}
