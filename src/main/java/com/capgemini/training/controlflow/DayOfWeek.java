package com.capgemini.training.controlflow;

/**
 * Day Of Week.
 * Level 3, question 11.
 *
 * @author Anamika Raj
 */
public class DayOfWeek {
    public static void main(String[] args) {
        // Require three command-line arguments in month, day, year order.
        final int EXPECTED_ARGUMENTS = 3;
        if (args.length != EXPECTED_ARGUMENTS) {
            System.out.println("Enter month day year as arguments");
            return;
        }

        // Convert the command-line values to integers.
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);
        final int MONTHS_PER_YEAR = 12, DAYS_PER_WEEK = 7;
        final int MONTH_OFFSET = 14, MARCH_OFFSET = 2, MONTH_FACTOR = 31;
        final int LEAP_CYCLE = 4, CENTURY = 100, FULL_CYCLE = 400;

        // Validate the calendar date at a basic level.
        if (m < 1 || m > MONTHS_PER_YEAR || d < 1 || d > MONTH_FACTOR || y < 1) {
            System.out.println("Invalid date");
            return;
        }

        // Validate the number of days in the selected month.
        int monthLength = 31;
        if (m == 4 || m == 6 || m == 9 || m == 11) {
            monthLength = 30;
        } else if (m == 2) {
            boolean leap = y % LEAP_CYCLE == 0
                    && (y % CENTURY != 0 || y % FULL_CYCLE == 0);
            monthLength = leap ? 29 : 28;
        }
        if (d > monthLength) {
            System.out.println("Invalid date");
            return;
        }

        // Apply the Gregorian formula with integer division.
        long y0 = (long) y - (MONTH_OFFSET - m) / MONTHS_PER_YEAR;
        long x = y0 + y0 / LEAP_CYCLE - y0 / CENTURY + y0 / FULL_CYCLE;
        int m0 = m + MONTHS_PER_YEAR * ((MONTH_OFFSET - m) / MONTHS_PER_YEAR)
                - MARCH_OFFSET;
        long d0 = (d + x + MONTH_FACTOR * m0 / MONTHS_PER_YEAR) % DAYS_PER_WEEK;

        // Print the day number, with zero representing Sunday.
        System.out.println(d0);
    }
}
