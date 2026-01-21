package org.interview.questions;

public class MissingNumberInArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 7, 8, 9, 10};
        int sum = 0;
        int expectedSum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        for (int i = 1; i <= 10; i++) {
            expectedSum = expectedSum + i;
        }

        System.out.println(arr.length);
        System.out.println("The Missing Number in the Array is " + (expectedSum - sum));


    }

}
