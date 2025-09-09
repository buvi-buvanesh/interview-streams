package com.example.streams.streams;

import java.util.Map;
import java.util.stream.Collectors;

public class CountOfEachCharacterString {

    public static void main(String[] args) {
        String sample="buvanesh kumar";


        Map<Character, Long> charCount = sample.chars()
                .mapToObj(ch -> (char) ch)
                .filter(ch -> ch != ' ')
                .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));

        charCount.forEach((key, value) -> System.out.println(key + " : " + value));


        sample.chars().mapToObj(ch->(char)ch)
                .filter(character -> character!=' ')
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()))
                .entrySet().forEach(System.out::println);
    }
}
