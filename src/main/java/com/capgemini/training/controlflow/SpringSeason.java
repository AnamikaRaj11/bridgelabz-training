package com.capgemini.training.controlflow;

/**
 * Spring Season.
 * Level 1, question 7.
 *
 * @author Anamika Raj
 */
public class SpringSeason {
    public static void main(String[] args) {
        // Check that two command-line arguments were provided.
        final int EXPECTED_ARGUMENTS = 2;
        if (args.length != EXPECTED_ARGUMENTS) {
            System.out.println("Enter month and day as arguments.");
            return;
        }

        // Read month and day, and define the spring boundaries.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        final int MARCH = 3, JUNE = 6, BOUNDARY_DAY = 20;
        final int FIRST_DAY = 1, LAST_DAY = 31;

        // March 20 through June 20 is inclusive.
        final int APRIL = 4, SHORT_MONTH_DAYS = 30;
        int monthLength = (month == APRIL || month == JUNE)
                ? SHORT_MONTH_DAYS : LAST_DAY;
        boolean validDay = day >= FIRST_DAY && day <= monthLength;
        boolean spring = validDay && ((month == MARCH && day >= BOUNDARY_DAY)
                || (month > MARCH && month < JUNE)
                || (month == JUNE && day <= BOUNDARY_DAY));

        // Display the season.
        if (spring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
