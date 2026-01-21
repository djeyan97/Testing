package org.interview.questions;

import java.util.Arrays;

public class FindDuplicatesUsingSorting {
    public static void main(String[] args) {

        int[] arr = {1,9,3,3,8,4,5,6,6,7,8,2};

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        for(int i=0; i < arr.length-1; i++){
            if(arr[i]==arr[i + 1]){
                System.out.println("The Duplicates in the Arrays are " +arr[i]);
                i++;
            }
        }
    }
}
