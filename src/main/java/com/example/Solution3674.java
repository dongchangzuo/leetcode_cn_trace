package com.example;

public class Solution3674 {

    public int minOperations(int[] nums) {

        boolean same = true;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[0]) {
                same = false;
                break;

            }
        }
        if (same) {
            return 0;
        }
        return 1;

    }
}
