package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SummingFirst2Element {

    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(9,10,3,4,5,6);

     int result= numbers.stream().limit(2).collect(Collectors.summingInt(i->i));
        System.out.println(result);

     int revisedREsult=numbers.stream().limit(2).mapToInt(Integer::intValue).sum();
        System.out.println(revisedREsult);

        int resultUsingReduce=numbers.stream().limit(2).reduce((a,b)->a+b).get();
        System.out.println(resultUsingReduce);
    }
}
