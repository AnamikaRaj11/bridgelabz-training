package com.capgemini.training.programmingelement;

/**
 * Average percentage in PCM.
 *
 * @author Anamika Raj
 */
public class AveragePCM {
    public static void main(String[] args) {
        // All three subjects have the same maximum mark.
        String name = "Sam";
        int maths = 94;
        int physics = 95;
        int chemistry = 96;
        int marksPerSubject = 100;
        int subjectCount = 3;
        double percentFactor = 100.0;

        int totalMarks = maths + physics + chemistry;
        int maximumMarks = marksPerSubject * subjectCount;
        double averagePercent = totalMarks * percentFactor / maximumMarks;

        System.out.printf("%s's average mark in PCM is %.2f%%.%n",
            name, averagePercent);
    }
}
