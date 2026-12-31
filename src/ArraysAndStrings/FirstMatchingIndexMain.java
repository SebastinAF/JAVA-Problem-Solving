package ArraysAndStrings;

class Solution50 {
    public int firstMatchingIndex(String s) {

        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) return i;
        }

        return -1;
    }
}

public class FirstMatchingIndexMain {

    public static void main(String[] args) {

        Solution50 S50 = new Solution50();

        System.out.println(S50.firstMatchingIndex("abcacbd"));
    }
}
