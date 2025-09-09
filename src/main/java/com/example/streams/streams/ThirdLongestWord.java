package com.example.streams.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ThirdLongestWord {

    public static void main(String[] args) {
        List<String> list=List.of("kiwi","app","or","j");


        list.stream().
                sorted((o1, o2) -> Integer.compare(o2.length(),o1.length())).
                skip(2).findFirst().ifPresent(System.out::println);

        //or

        list.stream().sorted(Comparator.comparingInt(String::length).reversed())
                        .skip(2).findFirst().ifPresent(System.out::println);

        //alphabetic sorting

        list.stream().sorted().skip(2).findFirst()
                .ifPresent(System.out::println);

    }
}
