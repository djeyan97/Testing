package org.interview.questions;

// to extract first or last characters from the string
public class ExtractCharacters {

    public static void main(String[] args) {

        String str = "DeepakJeyan";

        String FirstFive = str.substring(0, 6);
        System.out.println(FirstFive);

        String LastFive = str.substring(str.length()-5, str.length());
        System.out.println(LastFive);

    }













}
