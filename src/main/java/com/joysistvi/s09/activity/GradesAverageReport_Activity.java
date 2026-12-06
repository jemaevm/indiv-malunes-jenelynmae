package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {
    public static void main(String[] args) {

        // Program that reads student grades and displays a Grades Report
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline before using nextLine

        String[] subjects = new String[numberOfSubjects];
        String[] studentNames = new String[numberOfStudents];
        int[][] grades = new int[numberOfStudents][numberOfSubjects];
        double[] averages = new double[numberOfStudents];

        System.out.println();
        System.out.println("Enter subject names:");

        // Store every subject name in a one-dimensional array
        for (int subjectIndex = 0; subjectIndex < subjects.length; subjectIndex++) {
            System.out.print("Subject " + (subjectIndex + 1) + ": ");
            subjects[subjectIndex] = scanner.nextLine();
        }

        System.out.println();

        // Outer loop handles students, inner loop handles subjects
        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            System.out.print("Name of Student " + (studentIndex + 1) + ": ");
            studentNames[studentIndex] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");

            int total = 0; // stores the grade total of the current student

            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                System.out.print(subjects[subjectIndex] + ": ");
                grades[studentIndex][subjectIndex] = scanner.nextInt();
                total += grades[studentIndex][subjectIndex];
            }

            scanner.nextLine(); // prepare for the next student's name
            averages[studentIndex] = (double) total / numberOfSubjects;

            System.out.println();
        }

        System.out.println("Grades Report of Class Magalang");
        System.out.println("-----------------------------------------------------------------------------------------------------------");

        // Print the table header
        System.out.printf("%-15s", "Student");
        for (int subjectIndex = 0; subjectIndex < subjects.length; subjectIndex++) {
            System.out.printf("| %-12s ", subjects[subjectIndex]);
        }
        System.out.printf("| %-8s%n", "Average");

        System.out.println("-----------------------------------------------------------------------------------------------------------");

        // Print one row for every student
        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            System.out.printf("%-15s", studentNames[studentIndex]);

            // Print every grade in the current student's row
            for (int subjectIndex = 0; subjectIndex < numberOfSubjects; subjectIndex++) {
                System.out.printf("| %-12d ", grades[studentIndex][subjectIndex]);
            }

            // %.2f displays exactly two digits after the decimal point
            System.out.printf("| %-8.2f%n", averages[studentIndex]);
        }

        System.out.println("-----------------------------------------------------------------------------------------------------------");

        scanner.close();
    }
}
