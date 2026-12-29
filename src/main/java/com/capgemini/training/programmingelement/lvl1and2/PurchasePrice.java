package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Total purchase price.
 *
 * @author Anamika Raj
 */
public class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the unit price and the number of items purchased.
        System.out.print("Enter the unit price in INR: ");
        double unitPrice = input.nextDouble();
        System.out.print("Enter the quantity: ");
        int quantity = input.nextInt();
        double totalPrice = unitPrice * quantity;

        System.out.printf("The total purchase price is INR %.2f if "
            + "the quantity is %d and unit price is INR %.2f%n",
            totalPrice, quantity, unitPrice);
        input.close();
    }
}
