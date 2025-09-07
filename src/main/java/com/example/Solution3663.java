package com.example;

public class Solution3663 {
    public static void main(String[] args) {
        Solution3663 solution3663 = new Solution3663();
        int ans = solution3663.getLeastFrequentDigit(2233111);
        System.out.println(ans);
    }

    public int getLeastFrequentDigit(int n) {
        int[] container = new int[10];
        while (n > 0) {
            int last = n % 10;
            container[last] = container[last] + 1;
            n = n / 10;
        }

        int cnt = Integer.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < container.length; i++) {
            if (container[i] != 0 && container[i] < cnt) {
                cnt = container[i];
                ans = i;
            }
        }
        return ans;
    }
}
