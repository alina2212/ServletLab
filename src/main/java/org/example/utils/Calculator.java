package org.example.utils;

public class Calculator {

    /**
     * Multiplies number by 2
     * @param number input
     * @return number * 2
     */
    public static int multiplyByTwo(int number) {
        if (number > Integer.MAX_VALUE / 2) {
            throw new IllegalArgumentException("Number too large to multiply by 2");
        }

        if (number < Integer.MIN_VALUE / 2) {
            throw new IllegalArgumentException("Number too small to multiply by 2");
        }

        return number * 2;
    }
}
