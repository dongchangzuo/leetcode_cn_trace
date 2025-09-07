package com.example;

import java.util.HashMap;
import java.util.Map;

public class Solution454 {
    public static void main(String[] args) {
        Solution454 solution = new Solution454();
        int[] nums1 = {1, 2};
        int[] nums2 = {-2, -1};
        int[] nums3 = {-1, 2};
        int[] nums4 = {0, 2};
        System.out.println(solution.fourSumCount(nums1, nums2, nums3, nums4));
    }

    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {


        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();

        for (int k : nums1) {
            for (int i : nums2) {
                int sum = k + i;
                if (map1.containsKey(sum)) {
                    map1.put(sum, map1.get(sum) + 1);
                } else {
                    map1.put(sum, 1);
                }
            }
        }


        for (int k : nums3) {
            for (int i : nums4) {
                int sum = k + i;
                if (map2.containsKey(sum)) {
                    map2.put(sum, map2.get(sum) + 1);
                } else {
                    map2.put(sum, 1);
                }
            }
        }

        int ans = 0 ;

        for (int factor1:map1.keySet()){
            int factor2 = - factor1;
            if (map2.containsKey(factor2)){
                ans = ans+ map1.get(factor1)* map2.get(factor2);
            }
        }



        return ans;




    }
}
