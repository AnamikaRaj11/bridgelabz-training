package com.capgemini.training.controlflow;

import java.util.Scanner;

/**
 * Subject Grades.
 * Level 3, question 3.
 *
 * @author Anamika Raj
 */
public class SubjectGrades {
    public static void main(String[] args) {
        // Read the program inputs.
        Scanner input = new Scanner(System.in);
        // Read three subject marks, each out of 100.
        double physics = input.nextDouble();
        double chemistry = input.nextDouble();
        double maths = input.nextDouble();
        final int SUBJECT_COUNT = 3;
        final double FULL_MARKS = 100.0, MINIMUM_MARK = 0.0;
        final int GRADE_A = 80, GRADE_B = 70, GRADE_C = 60;
        final int GRADE_D = 50, GRADE_E = 40;

        // Validate the marks before calculating the percentage.
        boolean validMarks = physics >= MINIMUM_MARK && physics <= FULL_MARKS
                && chemistry >= MINIMUM_MARK && chemistry <= FULL_MARKS
                && maths >= MINIMUM_MARK && maths <= FULL_MARKS;

        if (validMarks) {
            // Compute the mean and percentage.
            double total = physics + chemistry + maths;
            double average = total / SUBJECT_COUNT;
            double percentage = total / (FULL_MARKS * SUBJECT_COUNT) * FULL_MARKS;
            char grade;
            String remarks;

            // Match the percentage against the worksheet's grade bands.
            if (percentage >= GRADE_A) {
                grade = 'A';
                remarks = "Level 4, above agency-normalized standards";
            } else if (percentage >= GRADE_B) {
                grade = 'B';
                remarks = "Level 3, at agency-normalized standards";
            } else if (percentage >= GRADE_C) {
                grade = 'C';
                remarks = "Level 2, below, but approaching "
                        + "agency-normalized standards";
            } else if (percentage >= GRADE_D) {
                grade = 'D';
                remarks = "Level 1, well below agency-normalized standards";
            } else if (percentage >= GRADE_E) {
                grade = 'E';
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = 'R';
                remarks = "Remedial standards";
            }

            // Display every requested result.
            System.out.printf("Average Mark: %.2f%n", average);
            System.out.printf("Percentage: %.2f%%%n", percentage);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        } else {
            System.out.println("Marks must be from 0 to 100");
        }

        // Close the input stream.
        input.close();
    }
}
