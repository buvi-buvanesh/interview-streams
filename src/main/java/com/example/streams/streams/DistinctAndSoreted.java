package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;

public class DistinctAndSoreted {
    public static void main(String[] args) {
        List<String >strings= Arrays.asList("kumar","buvanesh","kumar");

        strings.stream().distinct()
                .forEach(System.out::println);

        strings.stream().sorted().distinct().forEach(System.out::println);
    }
}
