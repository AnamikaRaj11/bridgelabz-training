package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Distribution of chocolates.
 *
 * @author Anamika Raj
 */
public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // The number of children must be positive.
        System.out.print("Enter the number of chocolates: ");
        int numberOfChocolates = input.nextInt();
        System.out.print("Enter the number of children: ");
        int numberOfChildren = input.nextInt();

        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.printf("The number of chocolates each child gets "
            + "is %d and the number of remaining chocolates is "
            + "%d%n", chocolatesPerChild, remainingChocolates);
        input.close();
    }
}
