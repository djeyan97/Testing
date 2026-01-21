package org.interview.questions;

public class CountCharacterOccurence{

    public static void main(String[] args) {
        String str = "I am Deepak Jeyan";

        int Result = str.length() - str.replace("a", "").length() ;
        System.out.println("The Number of Occurence of Character 'a': " + Result);
    }
}
