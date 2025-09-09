package com.example.streams.streams.Questions;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    public static void main(String[] args) {
        String testing = "trveuioe";
        int maxLength = 0;
        String maxSubstring = "";

        for (int i = 0; i < testing.length(); i++) {
            Set<Character> seen = new HashSet<>();
            StringBuilder current = new StringBuilder();

            for (int j = i; j < testing.length(); j++) {
                char ch = testing.charAt(j);
                if (seen.contains(ch)) {
                    break;
                }
                seen.add(ch);
                current.append(ch);
            }

            if (current.length() > maxLength) {
                maxLength = current.length();
                maxSubstring = current.toString();
            }
        }

        System.out.println("Longest substring without repeating characters: " + maxSubstring);
        System.out.println("Max length: " + maxLength);
    }
}
