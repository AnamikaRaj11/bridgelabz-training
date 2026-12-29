package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder.
 *
 * @author Anamika Raj
 */
public class CylinderVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PI = Math.PI;

        System.out.print("Enter the radius of the cylinder: ");
        double radius = input.nextDouble();
        System.out.print("Enter the height of the cylinder: ");
        double height = input.nextDouble();

        // Multiply the circular base area by the cylinder height.
        double baseArea = PI * radius * radius;
        double volume = baseArea * height;
        System.out.println("Volume of the cylinder = " + volume);
        input.close();
    }
}
