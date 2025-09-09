package com.example.streams.streams;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LengthOfEachWordInList {

    public static void main(String[] args) {
        List<String> words=List.of("buva","kumar","buvanesh");

       var result =words.stream().collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting()));

        System.out.println(result);


                 //length


        List<String> wordsnew = List.of("buva","kumar","buvanesh");

        wordsnew.stream().map(String::length).forEach(System.out::println);

        var resultnew = wordsnew.stream().collect(Collectors.toMap(
                word -> word,           // key: the word itself
                word -> word.length()   // value: length of the word
        ));

        System.out.println(resultnew);
    }
}
