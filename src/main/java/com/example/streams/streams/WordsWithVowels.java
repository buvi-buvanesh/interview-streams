package com.example.streams.streams;

import java.util.Arrays;

public class WordsWithVowels {

    public static void main(String[] args) {
        String sentence="hi man iam buvanesh";
        int k=3;
        String vowels="aeiouAEIOU";

        Arrays.stream(sentence.split(" ")).
                filter(WordsWithVowels::lengthStatus).
                forEach(System.out::println);
    }
    public static boolean lengthStatus(String word){
       int result= (int) word.chars().filter(ch->"aeiouAEIOU".indexOf(ch)!=-1).count();
        return result>=3?true:false;
    }
}
