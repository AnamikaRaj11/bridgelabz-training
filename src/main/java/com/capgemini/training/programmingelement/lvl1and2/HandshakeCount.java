package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Maximum number of handshakes.
 *
 * @author Anamika Raj
 */
public class HandshakeCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int PEOPLE_PER_HANDSHAKE = 2;
        final int SELF = 1;

        // Every unique pair of students can shake hands once.
        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();
        long handshakes = (long) numberOfStudents
            * (numberOfStudents - SELF) / PEOPLE_PER_HANDSHAKE;

        System.out.println("The maximum number of handshakes is "
            + handshakes);
        input.close();
    }
}
