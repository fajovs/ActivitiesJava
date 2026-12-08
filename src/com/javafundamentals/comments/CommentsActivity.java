package com.javafundamentals.comments;

public class CommentsActivity {

    public String name = "Jovaney Agda"; //Name of the Developer
    public int age = 35; //Age of the Developer
    public String course = "BSIT"; //Course of the Developer


    /*This method prints name, age, and course of the Developer
       Putting comments help readability in individual and team projects
    */
    public void exercise1(){
        System.out.println(name + " " + age + " " + course);
    }

    public void studentIntroduction(){
        System.out.println("My name is " + name + ". I'm " + age + " years old and I am a graduate of "+ course + ".");
    }
}
