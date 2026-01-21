package org.interview.questions;

public class FindDuplicatesUsingBruteForce {

    public static void main(String[] args) {

        int[] arr = {2,3,4,7,6,7,8,2,10};


        for(int i=0; i < arr.length; i++){
            for(int j= i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("The Duplicates in the Array are " + arr[i]);
                }
            }
        }
    }
}
