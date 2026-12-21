package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {
    public static void main(String[] args) {

        // Program that stores 5 numbers, then shows their sum and average
        Scanner scanner = new Scanner(System.in);

        int[] enteredNumbers = new int[5]; // array for the 5 user inputs

        System.out.println();
        System.out.println("=================================");
        System.out.println("       FIVE NUMBER ANALYZER");
        System.out.println("=================================");

        // Ask the user for 5 numbers
        for (int index = 0; index < enteredNumbers.length; index++) {
            System.out.print("Enter number " + (index + 1) + ": ");
            enteredNumbers[index] = scanner.nextInt();
        }

        System.out.println();
        System.out.println("----------- INPUT LIST -----------");
        System.out.print("Numbers entered: ");

        // Display the numbers in the same order
        for (int index = 0; index < enteredNumbers.length; index++) {
            System.out.print(enteredNumbers[index]);

            // Add a comma only if this is not the last number
            if (index < enteredNumbers.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("---------------------------------");

        int total = 0; // stores the sum of all numbers

        // Add each array value to the total
        for (int index = 0; index < enteredNumbers.length; index++) {
            total += enteredNumbers[index];
        }

        // Use double so the average can show decimal values
        double average = (double) total / enteredNumbers.length;

        System.out.println();
        System.out.println("------------- RESULTS ------------");
        System.out.println("Sum: " + total);
        System.out.println("Average: " + average);
        System.out.println("---------------------------------");

        int highestNumber = enteredNumbers[0];
        int lowestNumber = enteredNumbers[0];

        // Compare each number to find the highest and lowest values
        for (int index = 1; index < enteredNumbers.length; index++) {

            if (enteredNumbers[index] > highestNumber) {
                highestNumber = enteredNumbers[index];
            }

            if (enteredNumbers[index] < lowestNumber) {
                lowestNumber = enteredNumbers[index];
            }
        }

        System.out.println();
        System.out.println("--------- HIGHEST / LOWEST --------");
        System.out.println("Highest number: " + highestNumber);
        System.out.println("Lowest number: " + lowestNumber);
        System.out.println("=================================");
        System.out.println();

        scanner.close();
    }
}
