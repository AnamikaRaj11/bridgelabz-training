package com.capgemini.training.programmingelement;

/**
 * University fee discount.
 *
 * @author Anamika Raj
 */
public class FixedFeeDiscount {
    public static void main(String[] args) {
        // Calculate the discount before subtracting it from the fee.
        double fee = 125000.0;
        double discountPercent = 10.0;
        final double PERCENT_FACTOR = 100.0;
        double discount = fee * discountPercent / PERCENT_FACTOR;
        double finalFee = fee - discount;

        System.out.printf("The discount amount is INR %.2f and final "
            + "discounted fee is INR %.2f%n", discount, finalFee);
    }
}
