package com.example.streams.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GroupingByLength {
    public static void main(String[] args) {
        List<String>list=List.of("buvanesh","kumar","12345678","12345");
        System.out.println( list.stream().sorted(Comparator.comparingLong(i->i.length())).filter(i->i.length()>1).collect(Collectors.toList()));
        list.stream().collect(Collectors.groupingBy(str->str.length()))
                .entrySet().stream().filter(i->i.getKey()>1).forEach(System.out::println);
    }
}
