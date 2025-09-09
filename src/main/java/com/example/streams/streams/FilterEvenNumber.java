package com.example.streams.streams;

import java.util.Arrays;

public class FilterEvenNumber {

    public static void main(String[] args) {
        int []a={1,2,3,5,4};

        Arrays.stream(a).filter(num->num%2!=0).forEach(System.out::println);
    }
}
