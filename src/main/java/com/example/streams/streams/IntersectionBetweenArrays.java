package com.example.streams.streams;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class IntersectionBetweenArrays {

    public static void main(String[] args) {
        int []a={1,2,3,4,3};
        int []b={2,3,5};

        Set<Integer> integers= Arrays.stream(a).
                filter(i->Arrays.stream(b).anyMatch(x->x==i)).
                boxed().collect(Collectors.toSet());

        System.out.println("intersection between two arryas "+integers);
    }
}
