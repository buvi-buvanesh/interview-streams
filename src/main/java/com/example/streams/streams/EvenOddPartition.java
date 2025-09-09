package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddPartition {

    public static void main(String[] args) {
        List<Integer> integers=List.of(1,2,3,4,5,6);
        Map<Boolean, List<Integer>> map=
                integers.stream().collect(Collectors.partitioningBy(num->num%2==0));

        System.out.println("result "+map);
    }

    List<String[]> data = Arrays.asList(
            new String[]{"Alice", "30", "New York"},
            new String[]{"Bob", "invalid_age", "London"},
            new String[]{"Charlie", "25", "Paris"},
            new String[]{"David", "", "Berlin"},
            new String[]{"Eve", "35", "Tokyo"}
    );

//   Important Problem
//    List<Person> persons = data.stream()
//            // Map each String[] to an Optional<Person>
//            .map(array -> {
//                String name = array[0];
//                String ageStr = array[1];
//                String city = array[2];
//
//                // Attempt to parse age. If successful, create Optional<Person>, otherwise Optional.empty()
//                return parseAge(ageStr)
//                        .map(age -> new Person(name, age, city)); // Only create Person if age is present
//            })
//            // flatMap(Optional::stream) "flattens" the Stream<Optional<Person>>
//            // into a Stream<Person>, discarding empty Optionals
//            .flatMap(Optional::stream)
//            .collect(Collectors.toList());
//
//        System.out.println(persons);
//    // Expected Output: [Person{name='Alice', age=30}, Person{name='Charlie', age=25}, Person{name='Eve', age=35}]
//}

}
