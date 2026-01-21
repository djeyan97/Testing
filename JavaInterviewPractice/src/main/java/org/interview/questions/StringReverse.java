package org.interview.questions;

public class StringReverse {

    public static String reverseString(String str) {

        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }
        return reverse;
    }

    public static void main(String[] args) {
        String str = "DEEPAK";
        System.out.println(reverseString(str));

    }

}