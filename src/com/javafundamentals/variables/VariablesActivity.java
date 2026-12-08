package com.javafundamentals.variables;

public class VariablesActivity {

    private String name;
    private int age;
    private String course;
    private String studying;
    private String university;
    private String address;

    public void exercise1(){
        name = "Jovaney Agda";
        age = 35;
        course = "BSIT";
        studying = "JAVA fundamentals";

        String print = String.format("Name: %s \nAge: %d \nCourse: %s \nStudying: %s ", name, age, course, studying);
        System.out.print(print);

        course = "Bachelor of Science in Information Technology";
        studying = "Backend JAVA fundamentals";

        String printNew = String.format("Name: %s \nAge: %d \nCourse: %s \nStudying: %s \n", name, age, course, studying);
        System.out.print(printNew);

    }

    public  void exercise2(){
        name = "Jovaney Agda";
        age = 35;
        course = "BSIT";
        studying = "JAVA fundamentals";
        university = "ESSU";
        address = "City of Borongan";

        displayInformation(name, age, course, studying, university, address);

        studying = "Backend Java Fundamentals";
        university = "Eastern Samar State University";

        displayInformation(name, age, course, studying, university, address);
    }

    public void displayInformation(String name, int age, String course, String studying, String university, String address){
        String print = String.format("Name: %s \nAge: %d\nCourse: %s \nStudying: %s \nUniversity: %s \nAddress: %s \n", name, age, course, studying, university, address);
        System.out.print(print);
    }
}
