package com.example.streams.streams.SqlType;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class NonRepeatingCharacter8 {
    public static void main(String[] args) {
        String testing="sbhebviheis";
        var result = testing.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        ch -> ch,
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst();

        System.out.println(result);
    }
}
