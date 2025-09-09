package com.example.streams.streams;

import java.util.*;

public class CpuComputation {
    public static void main(String[] args) {
        String result = "AAABBB";
        int n = 2;
        StringBuilder output = new StringBuilder();

        Map<Character, Integer> mapping = new HashMap<>();
        for (char ch : result.toCharArray()) {
            mapping.put(ch, mapping.getOrDefault(ch, 0) + 1);
        }

        // cooldown map: char -> time it will be available again
        Map<Character, Integer> cooldown = new HashMap<>();

        int time = 0;
        int totalTasks = result.length();

        while (totalTasks > 0) {
            boolean taskScheduled = false;

            for (Map.Entry<Character, Integer> entry : mapping.entrySet()) {
                char ch = entry.getKey();
                int count = entry.getValue();

                // Check if task has remaining count and is not in cooldown
                if (count > 0 && (!cooldown.containsKey(ch) || cooldown.get(ch) <= time)) {
                    output.append(ch);
                    mapping.put(ch, count - 1);
                    cooldown.put(ch, time + n + 1); // update next available time
                    taskScheduled = true;
                    totalTasks--;
                    break;
                }
            }

            if (!taskScheduled) {
                output.append("_"); // idle
            }

            time++;
        }

        System.out.println("CPU Execution Order: " + output);
    }
}
