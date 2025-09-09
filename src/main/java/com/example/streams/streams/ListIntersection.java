package com.example.streams.streams;

import java.util.List;

public class ListIntersection {

    public static void main(String[] args) {

        List<Integer> list1=List.of(1,4,5,7);
        List<Integer> list2=List.of(2,3,4,1);

        list2.stream().filter(list1::contains).forEach(System.out::println);
    }
}
