package com.javafundamentals.typeconversion;

public class TypeConversionActivity {
    public void exercise1(){
        byte a = 50;
        short b = 120;
        int c = 200;
        long d = 400L;
        float e = 300.00f;
        double f = 500.00;
        char g = 'C';

        short widen1 = a;
        System.out.println(String.format("Original: %d, Widen: %d", a, widen1));
        int widen2 = g;
        System.out.println(String.format("Original: %c, Widen: %d", g, widen2));
        double widen3 = b;
        System.out.println(String.format("Original: %s, Widen: %f", b, widen3));
        long widen4 = c;
        System.out.println(String.format("Original: %d, Widen: %d", c, widen4));

        byte narrow1 = (byte) b;
        System.out.println(String.format("Original: %d, Narrow: %d", b, narrow1));
        long narrow2 = (long) e;
        System.out.println(String.format("Original: %f, Narrow: %d", e, narrow2));
        float narrow3 = (float) f;
        System.out.println(String.format("Original: %f, Narrow: %f", f, narrow3));
        int narrow4 = (int) d;
        System.out.println(String.format("Original: %d, Narrow: %d", d, narrow4));


        totalPrice(5, 98.99);


    }

    public void totalPrice(int quantity, double price){

        double total = quantity * price; //this automaticaly convert to the double
        System.out.println(String.format("Total in double format: %f", total));
        int convertedTotal = (int) total; //if a double is converted to int it will ignore the decimal places.
        System.out.println(String.format("Converted total (double to int): %d", convertedTotal));
    }
}
