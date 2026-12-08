package com.javafundamentals.student;

public class StudentsInfo {

    private String name = "Jovaney Agda";
    private int age = 35;
    private String course = "BSIT";

    public void displayStudentInfo(){
        String print = String.format("I'm %s, %d years old a graduate of %s", name ,age, course);
        System.out.println(print);
    }
}
