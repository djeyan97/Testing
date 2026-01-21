package org.interview.questions;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateChararcters {

    public static void main(String[] args) {

        String str = "Deepak Jeyan";

        Map<Character, Integer> map = new HashMap<Character, Integer>();
        char[] arr = str.toCharArray();
        int count = 1;

        for(int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], count);
            } else  {
                map.put(arr[i], map.get(arr[i]) + 1);
            }
        }

        for (Character key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.println("The Duplicate Characters in the name is "+ key + " - " + map.get(key));

            }
        }











    }

}
