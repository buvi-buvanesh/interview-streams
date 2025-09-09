package com.example.streams.streams;

import java.util.*;
import java.util.stream.Collectors;

public class FindFirstNonRepeatedChar {

    public static void main(String[] args) {
        String word="Java artJicles are Awesome";

   List<Character>list= word.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(i->i,LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()==1 && i.getKey()!=' ').map(i->i.getKey()).toList();

   list.stream().forEach(System.out::println);











       Optional<Character> result= word.chars().mapToObj(ch->(char)ch).
                collect(Collectors.groupingBy(i->i, LinkedHashMap::new,Collectors.counting())).
                entrySet().stream().filter(entry->entry.getValue()==1 && entry.getKey()!=' ').
                map(Map.Entry::getKey).findFirst();

        System.out.println(result.get());
    }
}
