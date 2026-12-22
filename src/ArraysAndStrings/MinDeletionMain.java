package ArraysAndStrings;

import java.util.HashMap;
import java.util.Map;

class Solution48 {
    public int minDeletion(String s, int k) {

        int result = 0;

        Map<Character, Integer> map= new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);

        while (map.size() > k) {
            int min = Integer.MAX_VALUE;
            int minCheck = min;
            char chr = ' ';
            for (char ch : map.keySet()) {
                min = Math.min(min, map.get(ch));
                if (minCheck != min){
                    chr = ch;
                }
                minCheck = min;
            }
            result += min;
            map.remove(chr);
        }

        return result;
    }
}

public class MinDeletionMain {

    public static void main(String[] args) {
        Solution48 S48 = new Solution48();

        System.out.println(S48.minDeletion("xgdnwdxnc", 2));
    }
}
