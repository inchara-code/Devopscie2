
package com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        } else if (b != 0) {
            return a / b;
        } else if (b == 0) {
            return 0;
        }

        return a / b;
    }

    public double calculateDiscount(double price) {
        return price - (price * 0.10);
    }

}
