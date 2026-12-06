package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {
    public static void main(String[] args) {

        String text = "CodeGo Java Programming";

        // Checks if the word "Java" exists inside the text
        System.out.println("contains(): " + text.contains("Java"));

        // Checks if the text ends with the word "Programming"
        System.out.println("endsWith(): " + text.endsWith("Programming"));

        // Checks if the text begins with the word "CodeGo"
        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        // Finds the first position of the word "Java"
        System.out.println("indexOf(): " + text.indexOf("Java"));

        // Removes extra spaces from the beginning and end of the text
        System.out.println("trim(): " + "  CodeGo Java Programming  ".trim());

        // Replaces the word "Java" with "C++"
        System.out.println("replace(): " + text.replace("Java", "C++"));

        // Converts the text into individual characters stored in an array
        System.out.println("toCharArray(): " + Arrays.toString("CodeGo".toCharArray()));

        // Converts the number 42 into a String value
        System.out.println("valueOf(): " + String.valueOf(42));
    }
}
