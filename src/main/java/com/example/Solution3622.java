package com.example;

public class Solution3622 {
    public boolean checkDivisibility(int n) {
        int sum = 0;
        int multi = 1;
        int copy =n;
        while (copy>0){
            int bit = copy % 10;
            copy= copy/10;
            sum = sum+bit;
            multi = multi * bit;
        }

        int s = sum+multi;

        return n % s == 0;
    }
}
