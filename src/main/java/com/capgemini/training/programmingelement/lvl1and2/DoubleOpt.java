package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Double operations and operator precedence.
 *
 * @author Anamika Raj
 */
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read three numbers; b must be nonzero.
        System.out.print("Enter a: ");
        double a = input.nextDouble();
        System.out.print("Enter b (nonzero): ");
        double b = input.nextDouble();
        System.out.print("Enter c: ");
        double c = input.nextDouble();

        // Multiplication, division and modulus precede addition.
        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;

        System.out.printf("a + b * c = %.2f%n", result1);
        System.out.printf("a * b + c = %.2f%n", result2);
        System.out.printf("c + a / b = %.2f%n", result3);
        System.out.printf("a %% b + c = %.2f%n", result4);
        input.close();
    }
}
