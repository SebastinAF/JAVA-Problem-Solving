package Arrays;

import java.util.Arrays;

class Solution65 {
    public int minOperations(int[] nums) {

        int[] newArr = new int[nums.length];
        int j = 0;
        for (int i : nums) newArr[j++] = i;

        

        return 2;
    }
}

public class MinOperationsMain {

    public static void main(String[] args) {
        Solution65 S65 = new Solution65();

        System.out.println(S65.minOperations(new int[]{0,2,1}));
    }
}
