package org.interview.questions;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindNONRepeatedCharacter {

    public static void main(String[] args) {
        String str = "Deepakjeyan";
        Map<Character, Integer> map = new LinkedHashMap<>();
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            if (!map.containsKey(str.charAt(i))) {
                map.put(str.charAt(i), 1);
            } else  {
                map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
            }
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("The Non-Repeated Character in this name is " + entry.getKey());
            }
        }

    }
}
