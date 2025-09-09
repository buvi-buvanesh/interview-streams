package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamLazy {
    public static void main(String[] args) throws InterruptedException {
        List<Integer>nums= Arrays.asList(1,2,3,4,5,6);

        Stream<Integer>stNums=nums.stream().
                filter(num->{
                    System.out.println("num-> "+num);
                    return num>2;
                });

        for (int i = 0; i < 3; i++) {
            System.out.println("before");
            Thread.sleep(1000);
            System.out.println("after");
        }

        //once terminal opersation is called then only intermediate will execute
        System.out.println(stNums.collect(Collectors.toList()));
    }
}
