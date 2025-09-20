package com.example;

import java.util.*;

public class Solution3684 {
    public int[] maxKDistinct(int[] nums, int k) {
        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();
        list.add(nums[nums.length - 1]);
        for (int i = nums.length - 2; i >= 0; i--) {
            if (list.size() >= k) {
                break;
            }
            int a = nums[i];
            int b = list.get(list.size() - 1);
            if (a != b) {
                list.add(a);
            }
        }
        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }
}
