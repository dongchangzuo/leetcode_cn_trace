package com.example;

import java.util.HashMap;
import java.util.Map;

public class Solution423 {
    public static void main(String[] args) {
        Solution423 solution = new Solution423();
        System.out.println(solution.originalDigits("owoztneoer"));
    }


    public String originalDigits(String s) {
        int[] nums = new int[10];

        int[] chars = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            chars[c - 'a']++;
        }

        // zero
        while (chars['z' - 'a'] > 0) {
            nums[0]++;
            chars['z' - 'a']--;
            chars['e' - 'a']--;
            chars['r' - 'a']--;
            chars['o' - 'a']--;
        }

        // two
        while (chars['w' - 'a'] > 0) {
            nums[2]++;
            chars['t' - 'a']--;
            chars['w' - 'a']--;
            chars['o' - 'a']--;
        }

        // four
        while (chars['u' - 'a'] > 0) {
            nums[4]++;
            chars['f' - 'a']--;
            chars['o' - 'a']--;
            chars['u' - 'a']--;
            chars['r' - 'a']--;
        }

        // six
        while (chars['x' - 'a'] > 0) {
            nums[6]++;
            chars['s' - 'a']--;
            chars['i' - 'a']--;
            chars['x' - 'a']--;
        }

        // eight
        while (chars['g' - 'a'] > 0) {
            nums[8]++;
            chars['e' - 'a']--;
            chars['i' - 'a']--;
            chars['g' - 'a']--;
            chars['h' - 'a']--;
            chars['t' - 'a']--;
        }

        // one
        while (chars['o' - 'a'] > 0) {
            nums[1]++;
            chars['o' - 'a']--;
            chars['n' - 'a']--;
            chars['e' - 'a']--;
        }

        //three
        while (chars['h' - 'a'] > 0) {
            nums[3]++;
            chars['t' - 'a']--;
            chars['h' - 'a']--;
            chars['r' - 'a']--;
            chars['e' - 'a']--;
            chars['e' - 'a']--;
        }

        //five
        while (chars['f' - 'a'] > 0) {
            nums[5]++;
            chars['f' - 'a']--;
            chars['i' - 'a']--;
            chars['v' - 'a']--;
            chars['e' - 'a']--;
        }

        //seven
        while (chars['s' - 'a'] > 0) {
            nums[7]++;
            chars['s' - 'a']--;
            chars['e' - 'a']--;
            chars['v' - 'a']--;
            chars['e' - 'a']--;
            chars['n' - 'a']--;
        }


        // nine
        while (chars['i' - 'a'] > 0) {
            nums[9]++;
            chars['n' - 'a']--;
            chars['i' - 'a']--;
            chars['n' - 'a']--;
            chars['e' - 'a']--;
        }


        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < nums.length; i++) {

            int cnt = nums[i];

            if (cnt > 0) {

                if (i == 0) {
                    sb.append("zero");
                } else if (i == 1) {
                    sb.append("one");

                } else if (i == 2) {
                    sb.append("two");
                } else if (i == 3) {
                    sb.append("three");
                } else if (i == 4) {
                    sb.append("four");
                } else if (i == 5) {
                    sb.append("five");
                } else if (i == 6) {
                    sb.append("six");

                } else if (i == 7) {
                    sb.append("seven");
                } else if (i == 8) {
                    sb.append("eight");
                } else {
                    sb.append("nine");
                }
            }
        }

        return sb.toString();


    }
}
