package com.joysistvi.s11.discussion;

public class JavaMethod {
    public static void main(String[] args) {

        greet("Winter");
        sum(30, 70);
    }

    static void greet(String name) {
        System.out.println("Hello, Welcome to Batch 526!");
        print("Hello, " + name);
    }

    static void sum(int a, int b) {
        System.out.println(a+ b);
    }

    static void print(String wordToPrint) {
        System.out.println(wordToPrint);
    }
}
