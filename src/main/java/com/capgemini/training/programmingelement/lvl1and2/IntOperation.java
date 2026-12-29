package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Integer operations and operator precedence.
 *
 * @author Anamika Raj
 */
public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Read three numbers; b must be nonzero.
        System.out.print("Enter a: ");
        int a = input.nextInt();
        System.out.print("Enter b (nonzero): ");
        int b = input.nextInt();
        System.out.print("Enter c: ");
        int c = input.nextInt();

        // Multiplication, division and modulus precede addition.
        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;

        System.out.printf("a + b * c = %d%n", result1);
        System.out.printf("a * b + c = %d%n", result2);
        System.out.printf("c + a / b = %d%n", result3);
        System.out.printf("a %% b + c = %d%n", result4);
        input.close();
    }
}
