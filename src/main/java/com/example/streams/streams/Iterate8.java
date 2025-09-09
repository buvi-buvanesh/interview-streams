package com.example.streams.streams;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Iterate8 {

    public static void main(String[] args) {

        IntStream.range(0,10).filter(i->i%2==0).forEach(System.out::println);

        Stream.iterate(1,num->num+1).
                filter(num->num%10==0).
                limit(10).
                forEach(System.out::println);
    }
}
