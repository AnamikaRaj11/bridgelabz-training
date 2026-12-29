package com.capgemini.training.programmingelement;

/**
 * Profit and profit percentage.
 *
 * @author Anamika Raj
 */
public class ProfitCalculation {
    public static void main(String[] args) {
        // A positive difference means profit; negative means loss.
        double costPrice = 129.0;
        double sellingPrice = 191.0;
        final double PERCENT_FACTOR = 100.0;

        double profit = sellingPrice - costPrice;
        double profitPercentage = profit / costPrice * PERCENT_FACTOR;

        System.out.printf("The Cost Price is INR %.2f and Selling Price"
            + " is INR %.2f%nThe Profit is INR %.2f and the Profit"
            + " Percentage is %.2f%%%n", costPrice, sellingPrice,
            profit, profitPercentage);
    }
}
