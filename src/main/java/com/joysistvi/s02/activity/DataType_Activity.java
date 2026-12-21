package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {

        String student_Name = "Jenelyn Mae V. Malunes";
        char section = 'A';
        byte student_Age = 18;
        short year_Level = 2;
        int enrollment_Count = 1500;
        long world_Population = 80000000;
        float body_Temperature = 36.6F;
        String degree_Celsius = "°C";
        double exact_Pi = 3.14159265359;
        boolean is_Java_Fun = true;

        System.out.println("=======================================================");      // Design
        System.out.println("                JAVA DATA TYPES ACTIVITY");                     // Title
        System.out.println("=======================================================");      // Design

        System.out.println("Student Name (String): " + student_Name);
        System.out.println("Section (char): " + section);
        System.out.println("Student Age (byte): " + student_Age);
        System.out.println("Year Level (short): " + year_Level);
        System.out.println("Enrollment Count (int): " + enrollment_Count);
        System.out.println("World Population (long): " + world_Population);
        System.out.print("Body Temperature (float): " + body_Temperature + " " + degree_Celsius);
        System.out.println();
        System.out.println("Exact Pi (double): " + exact_Pi);
        System.out.println("Is Java Fun? (boolean): " + is_Java_Fun);

        System.out.println("=======================================================");     // Design
        System.out.println();

    }
}