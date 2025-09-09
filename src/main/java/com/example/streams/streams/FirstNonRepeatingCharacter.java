package com.example.streams.streams;

import java.util.LinkedHashMap;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String temp="swiss";

      temp.chars().mapToObj(ch-> (char)ch).
                collect(Collectors.groupingBy(ch->ch, LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(ch->ch.getValue()==1).
                findFirst().ifPresent(System.out::println);

    }
}
