package com.capgemini.training.programmingelement;

/**
 * Equal distribution of pens.
 *
 * @author Anamika Raj
 */
public class PenDistribution {
    public static void main(String[] args) {
        // Integer division gives the share; modulus gives leftovers.
        int totalPens = 14;
        int students = 3;
        int pensPerStudent = totalPens / students;
        int remainingPens = totalPens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent
            + " and the remaining pen not distributed is "
            + remainingPens);
    }
}
