package com.example;

public class Solution3536 {
    public static void main(String[] args) {
        Solution3536 solution3663 = new Solution3536();
        solution3663.maxProduct(31);
    }

    public int maxProduct(int n) {
        int[] bits = new int[10];
        while (n > 0) {
            int bit = n % 10;
            n = n / 10;
            bits[bit] = bits[bit] + 1;
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < bits.length; i++) {
            for (int j = 0; j < bits.length; j++) {
                if (bits[i] > 0 && bits[j] > 0) {
                    if (i == j) {
                        if (bits[i] >= 2) {
                            int product = i * i;
                            if (product > max) {
                                max = product;
                            }
                        }
                    } else {
                        int product = i * j;
                        if (product > max) {
                            max = product;
                        }
                    }
                }
            }
        }
        return max;

    }
}
