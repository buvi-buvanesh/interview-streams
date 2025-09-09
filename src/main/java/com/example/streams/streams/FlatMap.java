package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FlatMap {


    public static void main(String[] args) {

        //used in multiDimensioanl elements

        List<List<Integer>> list=List.of(List.of(1,2,3),List.of(4,5,6));

        list.stream().flatMap(row->row.stream()).forEach(System.out::println);

        Integer[] []array={{1,2},{3,4},{5,6}};

        //we can sort all the element using flatmap

       List<Integer>integers= Arrays.stream(array).
                flatMap(row-> Arrays.stream(row)).
               toList();
        System.out.println(integers);
    }


}
