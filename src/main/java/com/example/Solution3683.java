package com.example;

public class Solution3683 {
    public int earliestTime(int[][] tasks) {
        int ans = Integer.MAX_VALUE;

        for (int[] task : tasks) {
            int end = task[0] + task[1];
            ans = Math.min(ans, end);
        }
        return ans;
    }
}
