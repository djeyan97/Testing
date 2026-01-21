package org.interview.questions;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {

        String str1 = "Stop";
        String str2 = "Pots";

        char[] arr1 = str1.toLowerCase().toCharArray();
        char[] arr2 = str2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("The Given String is Anagram");
        } else  {
            System.out.println("The Given String is not Anagram");
        }

    }
}
