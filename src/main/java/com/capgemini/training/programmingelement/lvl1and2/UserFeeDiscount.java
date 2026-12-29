package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * University fee discount with user input.
 *
 * @author Anamika Raj
 */
public class UserFeeDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PERCENT_FACTOR = 100.0;

        // Read the fee and the percentage discount.
        System.out.print("Enter the university fee: ");
        double fee = input.nextDouble();
        System.out.print("Enter the discount percentage: ");
        double discountPercent = input.nextDouble();

        double discount = fee * discountPercent / PERCENT_FACTOR;
        double finalFee = fee - discount;
        System.out.printf("The discount amount is INR %.2f and final "
            + "discounted fee is INR %.2f%n", discount, finalFee);
        input.close();
    }
}
