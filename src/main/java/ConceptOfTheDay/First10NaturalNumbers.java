package ConceptOfTheDay;

import java.util.stream.IntStream;

public class First10NaturalNumbers {

    public static void main(String[] args) {
        IntStream.range(1,10).forEach(System.out::println);
        System.out.println(IntStream.range(1,10).sum());
    }
}
