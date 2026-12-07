package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {
        String text = "CodeGo Java Programming";

        // contains() checks whether the text includes "Java".
        System.out.println("contains(): " + text.contains("Java"));

        // endsWith() checks whether the text ends with "Programming".
        System.out.println("endsWith(): " + text.endsWith("Programming"));

        // startsWith() checks whether the text begins with "CodeGo".
        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        // indexOf() returns the zero-based position of the first "Java".
        System.out.println("indexOf(): " + text.indexOf("Java"));

        // trim() removes whitespace from the beginning and end.
        String paddedText = "  CodeGo Java Programming  ";
        System.out.println("trim(): " + paddedText.trim());

        // replace() replaces "Java" with "C++".
        System.out.println("replace(): " + text.replace("Java", "C++"));

        // toCharArray() converts "CodeGo" into a character array.
        char[] characters = "CodeGo".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        // String.valueOf() converts the number 42 into a String.
        String convertedValue = String.valueOf(42);
        System.out.println("valueOf(): " + convertedValue);
    }
}