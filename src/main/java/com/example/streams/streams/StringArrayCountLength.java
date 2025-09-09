package com.example.streams.streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringArrayCountLength {

    public static void main(String[] args) {
        String [] str={"abc","cde","ffff","ffef"};

        Arrays.stream(str).map(String::length).forEach(System.out::println);

        Arrays.stream(str).collect(Collectors.toMap(i->i,String::length)).entrySet().stream().forEach(System.out::println);

        var result=Arrays.stream(str).collect(Collectors.groupingBy(String::new,Collectors.counting()));

        System.out.println(result);
    }
}
