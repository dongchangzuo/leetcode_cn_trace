package com.example;

public class Solution3637 {

    public boolean isTrionic(int[] nums) {
        int index1 = -1;
        int index2 = -1;

        int cnt = 0;

        for (int i = 1; i < nums.length - 1; i++) {

            if (nums[i] == nums[i - 1] || nums[i] == nums[i + 1]) {
                return false;
            }

            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                cnt++;
                index1 = i;
            }

            if (nums[i] < nums[i - 1] && nums[i] < nums[i + 1]) {
                cnt++;
                index2 = i;
            }

        }
        if (cnt > 2) {
            return false;
        }

        return index1 <= index2;

    }
}
