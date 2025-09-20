package com.example;

import java.util.List;

public class Solution3364 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int[] arr = new int[nums.size()];
        int sum = 0;
        for (int i = 0; i < nums.size(); i++) {
            sum = sum + nums.get(i);
            arr[i] = sum;
        }
        int max = Integer.MAX_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i; j < nums.size(); j++) {
                int gap = j - i + 1;
                if (gap >= l && gap <= r) {
                    int temp = arr[j] - arr[i] + nums.get(i);
                    if (temp > 0) {
                        max = Math.min(max, temp);
                    }
                }
            }
        }
        if (max == Integer.MAX_VALUE) {
            return -1;
        }
        return max;

    }
}
