package com.example.streams.streams;

import java.util.Arrays;
import java.util.OptionalDouble;

public class Reductionoperation {
    public static void main(String[] args) {
        int []age={1,2,3,4,5};
        int sum= Arrays.stream(age).sum();
        int count=(int)Arrays.stream(age).count();
        OptionalDouble avg=Arrays.stream(age).average();

    }
}
