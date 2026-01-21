package org.interview.questions;


// to reverse a each word in the sent6ence
public class ReverseEachWord {

    public static void main(String[] args) {

        String sentence = "My name is Deepak Jeyan";
        String[] words = sentence.split(" ");
        String result = "";

        for(String word : words){
            String reverseWord = "";

            for(int i = word.length()-1;i>=0;i--){
                reverseWord += word.charAt(i);
            }

            result += reverseWord + " ";

        }

        System.out.println(result.trim());

    }
}