package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;

public class ParallelStream {

    public static void main(String[] args) {
        List<Integer>nums= Arrays.asList(1,2,3,4,5);

        int []mod=nums.parallelStream().
                map(num->num*2).
                mapToInt(Integer::intValue).toArray();

        Arrays.stream(mod).forEach(System.out::println);

    }
}
