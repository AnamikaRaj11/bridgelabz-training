package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Total salary and bonus.
 *
 * @author Anamika Raj
 */
public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Salary and bonus together form the total income.
        System.out.print("Enter salary in INR: ");
        double salary = input.nextDouble();
        System.out.print("Enter bonus in INR: ");
        double bonus = input.nextDouble();
        double income = salary + bonus;

        System.out.printf("The salary is INR %.2f and bonus is "
            + "INR %.2f. Hence Total Income is INR %.2f%n",
            salary, bonus, income);
        input.close();
    }
}
