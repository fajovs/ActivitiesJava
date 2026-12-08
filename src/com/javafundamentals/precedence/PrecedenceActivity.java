package com.javafundamentals.precedence;

public class PrecedenceActivity {
    public void exercise1(){
        int a = 10;
        int b = 5;
        int c = 2;
        int d = 4;

        //base on my understanding of precedence in operators is ()-> */ -> +-. but if they are the same precedence I think I remember it's from left to right correct me if I am wrong.

        int result1 = a + b * c; //first is * operation then +. Output: 20
        System.out.println(result1);
        int result2 = (a + b) * c; // first is () then *. Output: 30
        System.out.println(result2);
        int result3 = a - b / c; // first is / then -. Output: 8
        System.out.println(result3);
        int result4 = a * b + c / d; // first is * and / then +. Output: 50
        System.out.println(result4);
        int result5 = (a + b) * (c - d); // first is () then *. Output: -30
        System.out.println(result5);
    }

    public void exercise2(){
        int a = 2;
        int b = 6;
        int c = 12;
        int d = 24;
        int e = 48;

        int result1 = a*b+c+d+e; //first * then addition
        System.out.println(result1);
        int result2 = e-d-c/(b*a); //first is () then / then -
        System.out.println(result2);
        int result3 = a = b = 10; //b is assigned with 10 as value. variable a is assigned with variables b value then result is assigned with the variable a value which is 10
        System.out.println(result3 + " "+ a + " " + b);
    }
}
