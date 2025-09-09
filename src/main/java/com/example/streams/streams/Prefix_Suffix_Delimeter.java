package com.example.streams.streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Prefix_Suffix_Delimeter {

    public static void main(String[] args) {
        String [] words={"buvsnrdh","kumsr","buvi"};

      String result=  Arrays.stream(words).map(word->"["+word+"]").collect(Collectors.joining(","));
        System.out.println(result);

       String revisedResult=  Arrays.stream(words).collect(Collectors.joining(",", "[", "]"));
        System.out.println(revisedResult);
    }
}
