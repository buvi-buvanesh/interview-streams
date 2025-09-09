package com.example.streams.streams.Questions;

public class MergeSortedArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 0, 0, 0};
        int[] b = {1, 3, 5};
        int m = 2;
        int n = 2;
        int k = a.length - 1;

        while (m >= 0 && n >= 0) {
            if (a[m] > b[n]) {
                a[k--] = a[m--];
            } else {
                a[k--] = b[n--];
            }
        }

        while (n >= 0) {
            a[k--] = b[n--];
        }

        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
