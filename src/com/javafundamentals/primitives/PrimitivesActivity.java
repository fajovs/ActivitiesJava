package com.javafundamentals.primitives;

public class PrimitivesActivity {

    public void exercise1(){
        byte age = 35; //It has a capacity off 100+ so it's reasonable to use byte for age
        short employees = 1200; //I can use Int and long hear but short is enough to declare number of employees for a small business
        int employeeNumber = 1234567890;//Int is commonly use for employee and student numbers
        long views = 1234563231457890L; //Long has the largest whole number capacity. It's reasonable to use views since overall views can reach billions and above.
        float price = 999.99f; //best use for prices
        double discount = 10.50; //best use for prices
        char symbol = '$'; //best use to identify characters, and symbols.
        boolean onSale = true; // best use for Conditional variables

        System.out.println(age);
        System.out.println(employees);
        System.out.println(employeeNumber);
        System.out.println(views);
        System.out.println(price);
        System.out.println(discount);
        System.out.println(symbol);
        System.out.println(onSale);

    }

    public void exercise2(){
        int student_id = 1234567890; // int is commonly use for identification numbers
        short age = 20; // short is best use for age because of its small capacity
        float studentGrade = 80.20f; // Both float and double is suitable for this because of decimal points
        double tuitionFee = 9600.00; // Both float and double is suitable for this because of decimal points
        char studentInitial = 'C'; // char is best use to handle single characters
        boolean isEnrolled = true; // boolean is best use for conditional variables
        short numberOfSubjects = 8; // since subjects will not exceed 100+ it is reasonable to use short
        double distanceToSchoolKm = 6.50; // float can be used on this also it depends on your preference since both handles decimals

        //I think its overkill to use long for this scenario, so I decided not to use long.

        System.out.println(student_id);
        System.out.println(age);
        System.out.println(studentGrade);
        System.out.println(tuitionFee);
        System.out.println(studentInitial);
        System.out.println(isEnrolled);
        System.out.println(numberOfSubjects);
        System.out.println(distanceToSchoolKm);

    }
}
