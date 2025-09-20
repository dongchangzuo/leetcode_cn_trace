package com.example;

public class Solution3541 {
    public int maxFreqSum(String s) {
        int a = 0;
        int b = 0;
        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            arr[c - 'a'] = arr[c - 'a'] + 1;
        }
        for (int i = 0; i < 26; i++) {
            if (i == 0 || i == 'e' - 'a' || i == 'i' - 'a' || i == 'o' - 'a' || i == 'u' - 'a') {
                if (arr[i] > a) {
                    a = arr[i];
                }
            } else {
                if (arr[i] > b) {
                    b = arr[i];
                }
            }

        }
        return a + b;
    }
}
