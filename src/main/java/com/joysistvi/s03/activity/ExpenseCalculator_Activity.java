package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    public static void main(String[] args) {

        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double expense;
        double percentage;
        double balance;

        System.out.println("============================================================");
        System.out.println("                MONTHLY EXPENSE BREAKDOWN");
        System.out.println("============================================================");
        expense = (foodAllowance + transportation + rent + utilityBill);
        System.out.printf("Total Income         : %.2f", income);
        System.out.println();
        System.out.println("------------------------------------------------------------");

        percentage = (foodAllowance / income) * 100;
        System.out.printf("Food Allowance       : %.1f", percentage);
        System.out.println("%");

        percentage = (transportation / income) * 100;
        System.out.printf("Transportation       : %.1f", percentage);
        System.out.println("%");

        percentage = (rent / income) * 100;

        System.out.printf("Rent                 : %.1f", percentage);
        System.out.println("%");

        percentage = (utilityBill / income) * 100;
        System.out.printf("Utility Bill         : %.1f", percentage);
        System.out.println("%");

        System.out.println("------------------------------------------------------------");

        balance = income - expense;

        System.out.printf("Remaining balance    : %.2f", balance);
        System.out.println();
        System.out.println("============================================================");

    }
}
