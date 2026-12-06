package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity {
    public static void main(String[] args) {

        // Program that simulates a mobile network USSD menu
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dial *1213# to access Luna Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();

        // Without loops, the user can retry only once
        if (!ussdCode.equals("*1213#")) {
            System.out.println("Invalid USSD Code. Please try again.");
            System.out.print("Enter USSD Code: ");
            ussdCode = scanner.nextLine();
        }

        if (ussdCode.equals("*1213#")) {

            System.out.println();
            System.out.println("* Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.print("Enter a choice: ");
            int mainChoice = scanner.nextInt();

            String promoName = "";
            String promoDetails = "";
            boolean isValidPromo = true;
            int promoChoice;

            switch (mainChoice) {
                case 1:
                    System.out.println();
                    System.out.println("*** Go+ Promos ***");
                    System.out.println("    [1] Go+99");
                    System.out.println("    [2] Go+129");
                    System.out.println("    [3] Go+149");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for Go+ promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "Go+99";
                            promoDetails = "Get 8 GB for all sites + 8GB";
                            break;
                        case 2:
                            promoName = "Go+129";
                            promoDetails = "Get 10 GB for all sites + 10GB";
                            break;
                        case 3:
                            promoName = "Go+149";
                            promoDetails = "Get 12 GB for all sites + 12GB";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 2:
                    System.out.println();
                    System.out.println("*** Go Promos ***");
                    System.out.println("    [1] Go50");
                    System.out.println("    [2] Go90");
                    System.out.println("    [3] Go120");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for Go promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "Go50";
                            promoDetails = "Get 5 GB for all sites";
                            break;
                        case 2:
                            promoName = "Go90";
                            promoDetails = "Get 10 GB for all sites";
                            break;
                        case 3:
                            promoName = "Go120";
                            promoDetails = "Get 15 GB for all sites";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.println("*** GoEXTRA Promos ***");
                    System.out.println("    [1] GoEXTRA99");
                    System.out.println("    [2] GoEXTRA129");
                    System.out.println("    [3] GoEXTRA149");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for GoEXTRA promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "GoEXTRA99";
                            promoDetails = "Get 8 GB + unli allnet texts";
                            break;
                        case 2:
                            promoName = "GoEXTRA129";
                            promoDetails = "Get 10 GB + unli allnet texts";
                            break;
                        case 3:
                            promoName = "GoEXTRA149";
                            promoDetails = "Get 12 GB + unli allnet texts";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 4:
                    System.out.println();
                    System.out.println("*** UNLI 5G Promos ***");
                    System.out.println("    [1] UNLI 5G 99");
                    System.out.println("    [2] UNLI 5G 149");
                    System.out.println("    [3] UNLI 5G 199");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for UNLI 5G promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "UNLI 5G 99";
                            promoDetails = "Unlimited 5G data";
                            break;
                        case 2:
                            promoName = "UNLI 5G 149";
                            promoDetails = "Unlimited 5G data";
                            break;
                        case 3:
                            promoName = "UNLI 5G 199";
                            promoDetails = "Unlimited 5G data";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 5:
                    System.out.println();
                    System.out.println("*** ALLNET Promos ***");
                    System.out.println("    [1] ALLNET99");
                    System.out.println("    [2] ALLNET149");
                    System.out.println("    [3] ALLNET199");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for ALLNET promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "ALLNET99";
                            promoDetails = "Unlimited calls and texts to all networks";
                            break;
                        case 2:
                            promoName = "ALLNET149";
                            promoDetails = "Unlimited calls and texts to all networks";
                            break;
                        case 3:
                            promoName = "ALLNET199";
                            promoDetails = "Unlimited calls and texts to all networks";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                default:
                    isValidPromo = false;
                    break;
            }

            if (isValidPromo) {
                System.out.println();
                System.out.println("*** " + promoName + " Promo ***");
                System.out.println("-> " + promoDetails);
                System.out.println("    [1] Subscribe");
                System.out.println("    [2] Exit");
                System.out.print("Enter a choice: ");
                int actionChoice = scanner.nextInt();

                if (actionChoice == 1) {
                    System.out.println();
                    System.out.println("You are now subscribed to " + promoName);
                } else if (actionChoice == 2) {
                    System.out.println();
                    System.out.println("Thank you for using Luna Services. Exiting..... ");
                } else {
                    System.out.println();
                    System.out.println("Invalid Option");
                }
            } else {
                System.out.println();
                System.out.println("Invalid Option");
            }

        } else {
            System.out.println("Invalid USSD Code. Access denied.");
        }

        scanner.close();
    }
}
