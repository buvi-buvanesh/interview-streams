package ConceptOfTheDay;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;

public class ReverseIntegerArray {
    public static void main(String[] args) {
        int[] array = {1, 1, 2, 3, 4, 5};


        IntStream.range(0, array.length)
                .map(i -> array[array.length - 1 - i])
                .forEach(System.out::println);
    }
}
