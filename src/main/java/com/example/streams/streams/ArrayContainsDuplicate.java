package com.example.streams.streams;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ArrayContainsDuplicate {

    public static void main(String[] args) {

        List<Integer>list=List.of(1,2,1,3,0,7);
        list.stream().collect(Collectors.groupingBy(num->num,Collectors.counting()))
                .entrySet().stream().filter(num->num.getValue()>1)
                .forEach(System.out::println);

        //simple way

        Set<Integer>integers=new HashSet<>();

       boolean result=list.stream().anyMatch(num->!integers.add(num));

        System.out.println(result);

        //more simple

        boolean simple=list.stream().distinct().count()!=list.size();

        System.out.println(simple);
    }
}
