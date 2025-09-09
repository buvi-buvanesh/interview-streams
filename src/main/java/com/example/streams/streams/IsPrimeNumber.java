package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class IsPrimeNumber {

    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(2,3,4,5,6);
        list.stream().filter(IsPrimeNumber::isprime).forEach(System.out::println);
    }

        public static boolean isprime(int number){
            System.out.println("number= "+(int)Math.sqrt(number));
        return IntStream.range(2, (int)Math.sqrt(number)).noneMatch(i->number%i==0);
        }

}
