package com.example.streams.streams.Questions;

import java.lang.reflect.Array;
import java.security.Key;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MajaorityElement {

    public static void main(String[] args) {
        int []a={1,2,2,4,5,5,6,7,7,7};

        Optional<Map.Entry<Integer, Long>> maxEntry = Arrays.stream(a)
                .boxed()
                .collect(Collectors.groupingBy(i -> i, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        maxEntry.ifPresent(entry ->
                System.out.println("Max Key: " + entry.getKey() + ", Count: " + entry.getValue()));
    }
}
