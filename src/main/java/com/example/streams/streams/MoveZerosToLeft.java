package com.example.streams.streams;

public class MoveZerosToLeft {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 3, 4, 5, 9};
        int n = arr.length;
        int[] result = new int[n];

        int index = n - 1; // start placing non-zeros from the end

        // Place non-zero elements from the end
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                result[index--] = arr[i];
            }
        }

        // Remaining positions are zeros (already default 0 in int array)

        // Copy back to original array if needed
        arr = result;

        // Print result
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
