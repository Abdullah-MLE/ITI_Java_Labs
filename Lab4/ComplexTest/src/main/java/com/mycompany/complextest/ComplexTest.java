/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.complextest;

/**
 *
 * @author hassan
 */
class Complex<T extends Number> {
    T real;
    T img;

    Complex(T real, T img) {
        this.real = real;
        this.img = img;
    }
}

public class ComplexTest {
    static <T extends Number> void add(Complex<T> a, Complex<T> b) {
        double real = a.real.doubleValue() + b.real.doubleValue();
        double img = a.img.doubleValue() + b.img.doubleValue();
        System.out.println("Sum = " + real + " + " + img + "i");
    }

    static <T extends Number> void subtract(Complex<T> a, Complex<T> b) {
        double real = a.real.doubleValue() - b.real.doubleValue();
        double img = a.img.doubleValue() - b.img.doubleValue();
        System.out.println("Difference = " + real + " + " + img + "i");
    }

    public static void main(String[] args) {
        Complex<Integer> a = new Complex<>(5, 7);
        Complex<Integer> b = new Complex<>(2, 3);

        add(a, b);       
        subtract(a, b);  
    }
}