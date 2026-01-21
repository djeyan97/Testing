package org.interview.questions;

import java.util.Arrays;

public class FindLargestAndSmallestInArray {

    public static void main(String[] args) {

    int[] arr = {2,8,19,86,49,-36,0,189};

    int largest = arr[0];
    int smallest = arr[0];

    for(int i = 1; i < arr.length; i++ ){
        if(arr[i] > largest){
            largest = arr[i];
        } else if(arr[i] < smallest){
            smallest = arr[i];
        }
    }
        System.out.println(Arrays.toString(arr));
        System.out.println(largest);
        System.out.println(smallest);
    }

}
