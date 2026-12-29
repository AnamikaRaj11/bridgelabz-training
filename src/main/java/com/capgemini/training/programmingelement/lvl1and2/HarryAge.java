package com.capgemini.training.programmingelement;

/**
 * Harry’s age in 2024.
 *
 * @author Anamika Raj
 */
public class HarryAge {
    public static void main(String[] args) {
        // Store the birth year and reference year.
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println(name + "'s age in " + currentYear
            + " is " + age);
    }
}
