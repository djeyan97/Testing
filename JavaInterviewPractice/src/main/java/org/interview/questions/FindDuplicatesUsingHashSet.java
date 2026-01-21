package org.interview.questions;

import java.util.HashSet;

public class FindDuplicatesUsingHashSet {
    public static void main(String[] args) {

        int[] arr = {45,89,100,3,667,45,12,89,23,10,0,2};
        HashSet<Integer> hashSet = new HashSet<>();

        for(int num : arr){
            if(!hashSet.add(num)){
                System.out.println("The Duplicates in the Arrays are " + num);
            }
        }










    }
}
