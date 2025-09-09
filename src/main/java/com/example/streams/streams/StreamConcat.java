package com.example.streams.streams;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamConcat {

    public static void main(String[] args) {
        List<String> nums= Arrays.asList("1","2","2","3");
        List<String>word=Arrays.asList("buvi","ki","buvanesh");

        Stream<String> stream= Stream.concat(nums.stream(),word.stream());

        stream.forEach(System.out::println);
    }


}
