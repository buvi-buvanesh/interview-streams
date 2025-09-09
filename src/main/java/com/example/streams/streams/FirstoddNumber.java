package com.example.streams.streams;

import java.util.List;

public class FirstoddNumber {

    public static void main(String[] args) {
        List<Integer> integers=List.of(2,3,5,7);

        integers.stream().filter(num->num%2!=0).findFirst()
                .ifPresent(System.out::println);
    }
}
