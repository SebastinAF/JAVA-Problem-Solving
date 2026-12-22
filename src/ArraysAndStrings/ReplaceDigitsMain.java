package ArraysAndStrings;

class Solution47 {
    public String replaceDigits(String s) {

        int oddIndices = 1;
        int length = s.length();

        StringBuilder sb = new StringBuilder(s);

        while (oddIndices < length) {
            sb.setCharAt(oddIndices, (char) (sb.charAt(oddIndices - 1) + (sb.charAt(oddIndices) - '0')));
            oddIndices += 2;
        }

        return sb.toString();
    }
}

public class ReplaceDigitsMain {

    public static void main(String[] args) {
        Solution47 S47 = new Solution47();

        System.out.println(S47.replaceDigits("a1b2c3d4e"));
    }
}
