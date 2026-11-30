package Arrays;

class Solution73 {
    public int longestMonotonicSubarray(int[] nums) {

        int n = nums.length;

        int result = 1;
        int descLen = 1;
        int ascLen = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                descLen++;
                ascLen = 1;
            } else if (nums[i] > nums[i - 1]) {
                ascLen++;
                descLen = 1;
            } else {
                descLen = ascLen = 1;
            }
            result = Math.max(result, Math.max(descLen, ascLen));
        }

        return result;
    }
}

public class LongestMonotonicSubarrayMain {

    public static void main(String[] args) {
        Solution73 S73 = new Solution73();

        System.out.println(S73.longestMonotonicSubarray(new int[]{1,3}));
    }
}

