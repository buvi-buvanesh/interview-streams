package com.example.streams.streams;

import java.util.stream.IntStream;

public class isPalindrome {
    public static void main(String[] args) {
        String word="madam+";

        boolean result= IntStream.range(0,word.length()/2).
                allMatch(index->word.charAt(index)==word.charAt(word.length()-1-index));
        System.out.println(result? "palindrome":"not palindrome");
    }
}
