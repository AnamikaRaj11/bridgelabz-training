package com.capgemini.training.programmingelement;

/**
 * Volume of Earth.
 *
 * @author Anamika Raj
 */
public class EarthVolume {
    public static void main(String[] args) {
        // Convert the radius first, then cube it for each unit.
        double radiusKm = 6378.0;
        final double KILOMETERS_PER_MILE = 1.6;
        final double SPHERE_FACTOR = 4.0 / 3.0;
        double radiusMiles = radiusKm / KILOMETERS_PER_MILE;

        double volumeKm = SPHERE_FACTOR * Math.PI
            * radiusKm * radiusKm * radiusKm;
        double volumeMiles = SPHERE_FACTOR * Math.PI
            * radiusMiles * radiusMiles * radiusMiles;

        System.out.printf("The volume of earth in cubic kilometers is "
            + "%.2f and cubic miles is %.2f%n",
            volumeKm, volumeMiles);
    }
}
