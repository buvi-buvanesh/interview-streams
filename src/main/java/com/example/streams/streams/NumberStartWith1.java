package com.example.streams.streams;

import java.util.Arrays;

public class NumberStartWith1 {

    public static void main(String[] args) {
        int[] arr = {12, 23, 134, 11, 67, 19, 145};

        Arrays.stream(arr).
                mapToObj(String::valueOf).
                filter(n->n.startsWith("1")).forEach(System.out::println);
    }
}
