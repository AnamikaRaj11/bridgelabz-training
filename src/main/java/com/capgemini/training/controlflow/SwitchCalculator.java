package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Switch Calculator.
 * Level 3, question 10.
 *
 * @author Anamika Raj
 */
public class SwitchCalculator {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read the two operands and the requested operator.
        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();
        double result = 0.0;
        boolean valid = true;

        // Dispatch the arithmetic operation using switch and break.
        switch (op) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                // Guard against a zero divisor.
                if (second == 0.0) {
                    System.out.println("Cannot divide by zero");
                    valid = false;
                } else {
                    result = first / second;
                }
                break;
            default:
                // Reject any operator outside the four supported values.
                System.out.println("Invalid Operator");
                valid = false;
        }

        // Display the result only after a valid operation.
        if (valid) {
            System.out.println("Result = " + result);
        }

        // Close the input stream.
        input.close();
    }
}
