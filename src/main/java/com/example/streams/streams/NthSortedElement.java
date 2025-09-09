package com.example.streams.streams;

import java.util.Arrays;

public class NthSortedElement {

    public static void main(String[] args) {
        int a[]={1,23,4,2,3};
        int n=3;

        Arrays.stream(a).sorted().skip(n-1).findFirst().
                ifPresent(System.out::println);


        Arrays.stream(a).sorted().skip(n-1).limit(1).forEach(System.out::println);
    }
}
