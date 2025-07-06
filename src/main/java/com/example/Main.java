package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }


    public int lengthAfterTransformations(String s, int t) {

        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }

        while (t > 0) {
            int[] temp = new int[26];
            for (int i = 0; i < 25; i++) {
                if (arr[i] > 0) {
                    temp[i+1] = arr[i];
                }
            }
            if (arr[25] > 0) {
                temp[0] = arr[25];
                temp[1] = (arr[25] + temp[1]) % 1000000007;
            }
            arr = temp;
            t--;
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            ans = ans + arr[i];
            ans = ans % 1000000007;
        }
        return ans;
    }


    public int countSubarrays(int[] nums) {
        int ans = 0;

        for (int i = 2; i < nums.length; i++) {
            int a = nums[i];
            int b = nums[i - 1];
            int c = nums[i - 2];

            if (a * 2 + c * 2 == b) {
                ans++;
            }

        }

        return ans;

    }

    public int minSetSize(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list.add(entry.getValue());
        }
        Collections.sort(list);
        int ans = 0;
        int length = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            if (length * 2 >= arr.length) {
                break;
            }
            length = length + list.get(i);
            ans++;
        }
        return ans;
    }

    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public int diagonalPrime(int[][] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int target = nums[i][i];
            if (isPrime(target)) {
                ans = Math.max(ans, target);
            }
        }
        for (int i = nums.length - 1; i >= 0; i--) {
            int target = nums[i][nums.length - 1 - i];
            if (isPrime(target)) {
                ans = Math.max(ans, target);
            }
        }
        return ans;
    }

    public int sumOfGoodNumbers(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int x = i - k;
            int y = i + k;
            int target = nums[i];
            if (x >= 0 && x < nums.length && y >= 0 && y < nums.length && nums[x] < target && nums[y] < target) {
                ans = ans + target;
                continue;
            }
            if ((x < 0 || x >= nums.length) && (y < 0 || y >= nums.length)) {
                ans = ans + nums[i];
                continue;
            }

            if (x >= 0 && x < nums.length && target > nums[x] && (y < 0 || y >= nums.length)) {
                ans = ans + nums[i];
                continue;
            }
            if ((x < 0 || x >= nums.length) && y >= 0 && y < nums.length && target > nums[y]) {
                ans = ans + nums[i];
                continue;
            }
        }
        return ans;
    }

    public int minOperations(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }

        return sum % k;
    }

    public int findClosest(int x, int y, int z) {

        int a = Math.abs(x - z);
        int b = Math.abs(y - z);
        if (a == b) {
            return 0;
        }
        if (a > b) {
            return 2;
        }
        return 1;
    }

    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int cnt = set.size();

        int end = -1;
        int start = -1;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.size() < cnt) {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }

            if (map.size() == cnt) {
                end = i;
                break;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == 1) {
                start = i;
                break;
            }
            map.put(nums[i], map.get(nums[i]) - 1);
        }

        int ans = 0;
        while (end < nums.length) {
            ans = ans + start + 1;
            end++;
            if (end >= nums.length) {
                break;
            }
            map.put(nums[end], map.getOrDefault(nums[end], 0) + 1);
            while (map.get(nums[start]) > 1) {
                map.put(nums[start], map.get(nums[start]) - 1);
                start++;
            }

        }
        return ans;
    }

    public int numRabbits(int[] answer) {

        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for (int i = 0; i < answer.length; i++) {

            if (!map.containsKey(answer[i])) {
                map.put(answer[i], 1);
            } else {

                int exists = map.get(answer[i]);

                if (exists == answer[i] + 1) {
                    ans = ans + exists;
                    map.put(answer[i], 1);
                } else {
                    map.put(answer[i], exists + 1);
                }
            }
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans = ans + entry.getKey() + 1;
        }

        return ans;

    }
}