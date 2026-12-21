package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {

        // Scenario: A delivery app only needs the distance traveled, not the direction.
        int distanceChange = -34;
        System.out.println("Math.abs(): " + Math.abs(distanceChange));

        // Scenario: A grading system chooses the higher score between two quiz attempts.
        int firstAttempt = 68;
        int secondAttempt = 72;
        System.out.println("Math.max(): " + Math.max(firstAttempt, secondAttempt));

        // Scenario: An online shop chooses the cheaper price between two sellers.
        int firstPrice = 56;
        int secondPrice = 65;
        System.out.println("Math.min(): " + Math.min(firstPrice, secondPrice));

        // Scenario: A science formula needs 2 multiplied by itself 5 times.
        int baseNumber = 2;
        int exponentNumber = 5;
        System.out.println("Math.pow(): " + Math.pow(baseNumber, exponentNumber));

        // Scenario: A geometry program finds the side length of a square with area 81.
        int squareArea = 144;
        System.out.println("Math.sqrt(): " + Math.sqrt(squareArea));

        // Scenario: A rating system converts 3.5 into the nearest whole-number rating.
        double rating = 3.5;
        System.out.println("Math.round(): " + Math.round(rating));

        // Scenario: A bus company must round up because partial seats cannot be used.
        double requiredSeats = 3.2;
        System.out.println("Math.ceil(): " + Math.ceil(requiredSeats));

        // Scenario: A warehouse counts only complete boxes, so partial boxes are removed.
        double boxCount = 3.8;
        System.out.println("Math.floor(): " + Math.floor(boxCount));

        // Scenario: A game uses a random decimal to decide a random event or prize.
        double randomValue = Math.random();
        System.out.println("Math.random(): " +  (int)(randomValue * 120));

        // Scenario: Banking and science applications use e^x for growth and decay formulas.
        double exponentValue = 4;
        System.out.println("Math.exp(): " + Math.exp(exponentValue));
    }
}
