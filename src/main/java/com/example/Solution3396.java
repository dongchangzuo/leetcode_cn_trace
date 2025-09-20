package com.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Solution3396 {
    public int minimumOperations(int[] nums) {


        Set<Integer> set = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > 1) {
                set.add(num);
            }
        }
        int ans = 0;
        for (int i = 0; i < nums.length; i = i + 3) {
            if (set.isEmpty()) {
                break;
            }
            map.put(nums[i], map.get(nums[i]) - 1);
            if (map.get(nums[i]) == 1) {
                set.remove(nums[i]);
            }
            if (i + 1 < nums.length) {
                map.put(nums[i + 1], map.get(nums[i + 1]) - 1);
                if (map.get(nums[i + 1]) == 1) {
                    set.remove(nums[i + 1]);
                }

            }
            if (i + 2 < nums.length) {
                map.put(nums[i + 2], map.get(nums[i + 2]) - 1);
                if (map.get(nums[i + 2]) == 1) {
                    set.remove(nums[i + 2]);
                }
            }
            ans++;

        }

        return ans;


    }
}
