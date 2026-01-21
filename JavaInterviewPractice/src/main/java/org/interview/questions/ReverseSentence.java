package org.interview.questions;

public class ReverseSentence {

    public static void main(String[] args) {

        String original = "I am learning Java Program";
        String reversed = "";

        String[] arr =  original.split(" ");
        for (int i = arr.length - 1; i >= 0; i--) {
            reversed = reversed + arr[i] + " ";
        }

        System.out.println(reversed);

    }
}
