package com.example.streams.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class Grouping {

    public static void main(String[] args) {
        Integer[] a = {1, 2, 4, 7, 5, 6, 6, 5, 3, 8, 1};
        Map<String, Integer> result = Map.of("buvanesh", 1, "kumar", 2);

        result.entrySet()
                .stream()
                .sorted(Comparator.comparingInt((Map.Entry<String, Integer> entry) -> entry.getValue()).reversed())
                .forEach(System.out::println);


        String name="buvaneshbuvanesh";
       Character[]names={'b','u','b'};
        Map<Integer, Long> groupedCounts = Arrays.stream(a)
                .collect(Collectors.groupingBy(
                        integer -> integer, // Grouping key
                        Collectors.counting() // Count the occurrences
                ));

        Map<Character, Long> groupednameCounts = Arrays.stream(names)
                .collect(Collectors.groupingBy(
                        integer -> integer, // Grouping key
                        Collectors.counting() // Count the occurrences
                ));

        System.out.println(groupednameCounts);

        groupedCounts.forEach((key, value) ->
                System.out.println("Element: " + key + ", Count: " + value));
    }
}
