package com.javafundamentals.operators;

public class OperatorsActivity {

    public void exercise1(){
        int number1 = 25;
        int number2 = 7;
        double number3 = 30.5;
        double number4 = 2.3;

        System.out.println( number1 + " + " + number2 + " = " + (number1+number2));
        System.out.println( number1 + " - " + number2 + " = " + (number1-number2));
        System.out.println( number1 + " * " + number2 + " = " + (number1*number2));
        System.out.println( number1 + " / " + number2 + " = " + (number1/number2));
        System.out.println( number1 + " % " + number2 + " = " + (number1%number2));
        System.out.println( number3 + " % " + number4 + " = " + (number3%number4));

        //Integer and Decimal division's difference is integers return whole number as answer while decimal returns decimal values as answer.

    }

    public void exercise2(){

        //declared quantity as int because of whole numbers
        int keyboardQuantity = 2;
        int mouseQuantity = 3;
        int monitorQuantity = 1;

        //declared prices as double because of decimal places and price
        double keyboardPrice = 850.50;
        double mousePrice = 450.75;
        double monitorPrice = 5500.00;

        //declared double for cash to be consistent, but I can also use int because if it is used in an arithmetic with a float or double it will become a decimal
        double cash = 10000;

        //declared double for subtotal and total for consistency and accuracy
        double keyboardSubTotal = keyboardQuantity * keyboardPrice;
        double mouseSubTotal = mouseQuantity * mousePrice;
        double monitorSubTotal = monitorQuantity * monitorPrice;

        double total = keyboardSubTotal + mouseSubTotal + monitorSubTotal;

        double discount = .80; //discount for 20%

        //Formatted the decimal places in 2
        System.out.print(String.format("Keyboard: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", keyboardQuantity, keyboardPrice, keyboardSubTotal));
        System.out.print(String.format("Mouse: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", mouseQuantity, mousePrice, mouseSubTotal));
        System.out.print(String.format("Monitor: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", monitorQuantity, monitorPrice, monitorSubTotal));
        System.out.print(String.format("Total: %.2f PHP Total\n", total));
        System.out.print(String.format("Cash : %.2f\n", cash));
        System.out.print(String.format("Change : %.2f\n", cash - (total*discount)));

    }

    public void exercise3(){
        int number = 10;

        //I approach this way to show the actual process happened for each operation;

        int sumPrefix = ++number; //number value is incremented before the value is assigned. Output : 11
        System.out.println(sumPrefix); //Output: 11.
        System.out.println(number); //Output 11 after sumPrefix


        int sumPostfix = number++; //number value is incremented after the value is assigned. Previous Value = 11(Because of the sumPrefix) Output: 11.
        System.out.println(sumPostfix); //Output: 11.
        System.out.println(number);//Output 12 after sumPostfix


        int difPrefix = --number; //number value is decremented before the value is assigned. Previous Value = 12(after sumPostfix). Output: 11.
        System.out.println(difPrefix); //Output: 11.
        System.out.println(number);//Output 11 after difPrefix


        int difPostfix = number--; //number value is decremented after the value is assigned. Previous Value = 11(after difPrefix).
        System.out.println(difPostfix); //Output= 11.
        System.out.println(number);//Output 10 after difPostfix

    }

    public void exercise4(){
        int score = 100;

        score += 50;// this is the same as score = score + 50
        System.out.println(score);

        score += 20;//this is the same as score = score - 20
        System.out.println(score);

        score *= 2;// this is the same as score = score * 2
        System.out.println(score);

        score /= 4;// this is the same as score = score / 4
        System.out.println(score);

        score %= 7;// this is the same as score = score % 7. The output should be the remainder
        System.out.println(score);
    }

}
