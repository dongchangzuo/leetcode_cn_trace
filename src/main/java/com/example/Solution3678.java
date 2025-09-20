package com.example;

import java.util.HashSet;
import java.util.Set;

public class Solution3678 {
    public int smallestAbsent(int[] nums) {

        Set<Integer> set = new HashSet<>();
        int sum = 0;

        for (int num : nums) {
            sum = sum + num;
            set.add(num);
        }

        int avg = sum / nums.length;

        int p = avg + 1;

        if (p <= 1) {
            p = 1;
        }


        while (set.contains(p)) {
            p++;
        }

        return p;


    }
}
