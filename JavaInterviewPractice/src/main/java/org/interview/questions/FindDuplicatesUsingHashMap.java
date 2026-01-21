package org.interview.questions;

import java.util.Arrays;
import java.util.HashMap;

public class FindDuplicatesUsingHashMap {
    public static void main(String[] args) {

        int[] arr = {3, 2, 3, 5, 5, 2, 10, 8, 7};
        System.out.println(Arrays.toString(arr));

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int x : arr) {
            if (!map.containsKey(x)) {
                map.put(x, 1);
            } else {
                map.put(x, map.get(x) + 1);
            }
        }

        for (Integer x : map.keySet()) {
            if (map.get(x) > 1) {
                System.out.println("The Duplicates in the Array are " + x);
            }
        }
    }

}
