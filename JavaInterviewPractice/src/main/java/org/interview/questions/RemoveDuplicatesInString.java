package org.interview.questions;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicatesInString {
    public static void main(String[] args) {

        String original = "Java is great and java is fun";
        String[] words = original.toLowerCase().split(" ");

        LinkedHashSet<String> set = new LinkedHashSet<>(Arrays.asList(words));

        String result = String.join(" ", set);

        System.out.println("Original String: " + original);
        System.out.println("Result: " + result);

    }
}
