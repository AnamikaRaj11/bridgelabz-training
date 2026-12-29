package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Travel distance and time with user input.
 *
 * @author Anamika Raj
 */
public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int MINUTES_PER_HOUR = 60;

        // Read full names and city names, including spaces.
        System.out.print("Enter traveler name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter intermediate city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter first leg distance in miles: ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter first leg time (hours minutes): ");
        int firstHours = input.nextInt();
        int firstMinutes = input.nextInt();

        System.out.print("Enter second leg distance in miles: ");
        double distanceViaToFinalCity = input.nextDouble();
        System.out.print("Enter second leg time (hours minutes): ");
        int secondHours = input.nextInt();
        int secondMinutes = input.nextInt();

        // Convert both durations to minutes before adding.
        int timeFromToVia = firstHours * MINUTES_PER_HOUR + firstMinutes;
        int timeViaToFinalCity = secondHours * MINUTES_PER_HOUR
            + secondMinutes;
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.printf("%s travels from %s to %s via %s.%n",
            name, fromCity, toCity, viaCity);
        System.out.printf("Total distance: %.2f miles%n"
            + "Total time: %d minutes%n", totalDistance, totalTime);
        input.close();
    }
}
