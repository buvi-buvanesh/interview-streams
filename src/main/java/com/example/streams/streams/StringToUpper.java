package com.example.streams.streams;

import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StringToUpper {
    public static void main(String[] args) {
        String result="roflki";

        String transformed = IntStream.range(0, result.length())
                .mapToObj(i -> String.valueOf((char) (result.charAt(i) + 26)))
                .collect(Collectors.joining());    }
}
