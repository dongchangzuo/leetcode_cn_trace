package com.example;

import java.util.List;
import java.util.ArrayList;

public class Solution1432 {

    public static void main(String[] args) {
        Solution1432 solution = new Solution1432();
        System.out.println(solution.maxDiff(1234));
    }

    public int maxDiff(int num) {
        List<Integer> digits = new ArrayList<>();
        while (num > 0) {
            digits.add(num % 10);
            num /= 10;
        }
        if (digits.get(digits.size() - 1) == 9) {
            
        }
       
    }

    public long minCuttingCost(int n, int m, int k) {
        int cost  = 0 ;

        while (n>5) {
            int len1= n-5;
            int len2 = 5;
            cost = cost+len1* len2;
            n = len1;
        }

        while (m>5) {
            int len1 = m-5;
            int len2 = 5;
            cost = cost + len1 *len2;
            m=len1;
            
        }

        return cost;
        
    }

    public int smallestIndex(int[] nums) {

        for(int i = 0 ; i< nums.length; i++){
            int num = nums[i];
            int sum = 0 ;
            while (num !=0) {
                int delta = num% 10;
                sum = sum+delta;
                num = num/10;
                
            }
            if (sum == i) {
                return i;
            }
        }
        return -1;
        
    }
    
}
