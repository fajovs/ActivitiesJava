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
        System.out.println( number3 + " / " + number4 + " = " + (number3%number4));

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

        //Formatted the decimal places in 2
        System.out.print(String.format("Keyboard: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", keyboardQuantity, keyboardPrice, keyboardSubTotal));
        System.out.print(String.format("Mouse: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", mouseQuantity, mousePrice, mouseSubTotal));
        System.out.print(String.format("Monitor: %d pc/s  %.2f PHP per unit = %.2f PHP Subtotal\n", monitorQuantity, monitorPrice, monitorSubTotal));
        System.out.print(String.format("Total: %.2f PHP Total\n", total));
        System.out.print(String.format("Cash : %.2f\n", cash));
        System.out.print(String.format("Change : %.2f\n", (cash - total)));

    }

}
