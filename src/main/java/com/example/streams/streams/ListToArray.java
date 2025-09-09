package com.example.streams.streams;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListToArray {

    public static void main(String[] args) {
        List<Integer>list= Arrays.asList(1,2,3,4,5);
        Map<Integer,Integer> map=new HashMap<>();
        //instead of list converting to normal Integer

        Integer[]b=list.stream().toArray(Integer[]::new);

        System.out.println(b);

        //converting to normal int
        int[] a = list.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(a.toString());
    }
}
