package com.example.streams.streams;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;

import java.util.Arrays;
import java.util.stream.Stream;

public class FindAnyandFindFirst {
    public static void main(String[] args) {
        int[]a={1,2,3,4,5};
        long b=Arrays.stream(a).findAny().getAsInt();
        System.out.println(Arrays.stream(a).findAny().getAsInt());
        System.out.println(Arrays.stream(a).findFirst().getAsInt());
    }
}
