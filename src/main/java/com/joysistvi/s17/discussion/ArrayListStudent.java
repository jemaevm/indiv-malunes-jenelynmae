package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.List;

public class ArrayListStudent {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(52601, "Holly Gale", "BSIT", 3));
        students.add(new Student(52602, "Lucy Ember", "BSCPE", 4));
        students.add(new Student(52603, "Ryri Tempest", "BSIT", 2));

        students.forEach(System.out::println);
    }
}