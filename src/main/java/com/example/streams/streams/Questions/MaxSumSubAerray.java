package com.example.streams.streams.Questions;

public class MaxSumSubAerray {
    public static void main(String[] args) {
        int[] a = {2, 3, -2, -5, 6, -1, 4};
        int maxSum = Integer.MIN_VALUE;
        for (int i=0;i<a.length;i++){
            int sum=0;
            for (int j=i;j<a.length;j++){
                sum+=a[j];
                maxSum=Math.max(maxSum,sum);
            }
        }
        System.out.println("maximum subarrua "+ maxSum);
    }
}
