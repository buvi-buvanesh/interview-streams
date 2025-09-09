package com.example.streams.streams.Questions;

public class MinimumLengthSubarray {

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        int target = 7;

        int sum = 0;
        int minLength = Integer.MAX_VALUE;
        int start = 0;

        // sliding window logic
        for (int end = 0; end < a.length; end++) {
            sum += a[end];

            while (sum >= target) {
                int currentLength = end - start + 1;
                minLength = Math.min(minLength, currentLength);
                sum -= a[start];
                start++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No subarray found with sum ≥ " + target);
        } else {
            System.out.println("Minimum length of subarray with sum ≥ " + target + " is: " + minLength);
        }
    }
}
