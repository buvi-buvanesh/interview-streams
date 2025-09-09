package com.example.streams.streams.Questions;

public class MaxProductSubarray {

    public static void main(String[] args) {
        int[] a = {2, 3, -2, -5, 6, -1, 4};
        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            int product = 1;
            for (int j = i; j < a.length; j++) {
                product *= a[j];
                maxProduct = Math.max(maxProduct, product);
            }
        }

        System.out.println("Maximum subarray product value: " + maxProduct);
    }
}
