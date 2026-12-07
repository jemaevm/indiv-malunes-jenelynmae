package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "student@codego.com";
        String registeredPassword = "Java2026";

        int attempts = 1;
        boolean isLoggedIn = false; // remembers if the login succeeded

        while (attempts <= 3 && !isLoggedIn) {

            System.out.println("=== LOGIN ===");

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                isLoggedIn = true;
                System.out.println("Login successful. Welcome to CodeGo");
            } else {
                System.out.println("Invalid email or password.");
            }

            System.out.println();
            attempts++;
        }

        if (!isLoggedIn) {
            System.out.println("Your account access has too many attempts. Exiting program.");
        }

        scanner.close();
    }
}



