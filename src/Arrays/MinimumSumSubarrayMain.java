package Arrays;

import java.util.List;

class Solution72 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {

        int n = nums.size();
        int min = Integer.MAX_VALUE;

        for (int  i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum += nums.get(j);
                int length = j - i + 1;

                if (length >= l && length <= r && sum > 0) min = Math.min(min, sum);

                if (length > r) break;
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}

public class MinimumSumSubarrayMain {
    public static void main(String[] args) {
        Solution72 S72 = new Solution72();

        System.out.println(S72.minimumSumSubarray(List.of(3, -2, 1, 4), 2, 3));
    }
}
