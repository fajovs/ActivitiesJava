package com.javafundamentals.conditionals;

public class ConditionalsActivity {

    public void exercise1(){
        String name = "Jovaney Agda";
        int score = 90;


        if(score > 74 && score <= 100){
            if(score >= 90){
                System.out.printf("%s got a score of %d. Got an Excellent remark and eligible of Academic Award%n", name, score);
            } else if (score >= 85 && score < 90) {
                System.out.printf("%s got a score of %d. Got a Very good remark%n", name, score);
            } else if (score >= 80 && score < 85) {
                System.out.printf("%s got a score of %d. Got a Good remark%n", name, score);
            } else if (score >= 75 && score <= 79) {
                System.out.printf("%s got a score of %d. Got a Good remark%n", name, score);
            }
        }else if(score < 75 && score > 0){
            System.out.printf("%s got a score of %d. Unfortunately got a fail remark%n", name, score);
        } else{
            System.out.println("Invalid Score");
        }
    }

    public void exercise2(String user, String pass){
        String username = "username";
        String password = "password";
        boolean verified = true;
        boolean active = (username == user && password == pass) ? true : false;

        if(active){
            if(verified){
                System.out.println("Welcome back User");
            }else{
                System.out.println("Please Verify account");
            }
        }else{
            System.out.println("Retry Incorrect credentials");
        }

    }
}
