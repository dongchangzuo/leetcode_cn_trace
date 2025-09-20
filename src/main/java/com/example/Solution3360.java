package com.example;

public class Solution3360 {
    public boolean canAliceWin(int n) {
        int cnt = 10;
        int round = 0;
        while (n >= cnt) {
            n = n - cnt;
            round++;
            cnt--;
        }

        return round % 2 != 0;


    }
}
