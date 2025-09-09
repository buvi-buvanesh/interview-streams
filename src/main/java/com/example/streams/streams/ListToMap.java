package com.example.streams.streams;
import java.util.*;
import java.util.stream.Collectors;

public class ListToMap {
    public static void main(String[] args) {
        List<Student> persons = Arrays.asList(
                new Student(1, "buvanesh", "kumar"),
                new Student(2, "aruns", "kumar"),
                new Student(3, "Jamir", "eve")
        );



        // Convert List to Map
         Map<Integer,String>mapped= persons.stream()
                .collect(Collectors.toMap(Student::getId, Student::getlName));

        System.out.println(mapped);
    }
}
