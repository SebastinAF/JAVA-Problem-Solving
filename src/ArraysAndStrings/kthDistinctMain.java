package ArraysAndStrings;

import java.util.LinkedHashMap;

class Solution49 {
    public String kthDistinct(String[] arr, int k) {

        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        int count = 1;

        for (String str : map.keySet()) {
            if (map.get(str) == 1 && k == count) {
                return str;
            } else if (map.get(str) == 1) count++;
        }

        return "";
    }
}

public class kthDistinctMain {

    public static void main(String[] args) {
        Solution49 S49 = new Solution49();

        System.out.println(S49.kthDistinct(new String[]{"d","b","c","b","c","b"}, 2));
    }
}
