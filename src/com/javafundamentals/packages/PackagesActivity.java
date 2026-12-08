package com.javafundamentals.packages;

import com.javafundamentals.student.StudentsInfo;

public class PackagesActivity {

    private String name = "Jovaney Agda";
    private String course = "BSIT";
    private String yearGraduated = "2023";

    public void exercise1(){
        System.out.println( "Name: " + name +"\nCourse: " + course + "\nYear Graduated: "+ yearGraduated);
    }

    public void exercise2(){
        StudentsInfo student = new StudentsInfo();

        student.displayStudentInfo();
    }
}
