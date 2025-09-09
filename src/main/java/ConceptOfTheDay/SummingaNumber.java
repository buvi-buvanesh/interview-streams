package ConceptOfTheDay;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SummingaNumber {

    public static void main(String[] args) {
        int number=123456;
       int sum= Stream.of(String.valueOf(number).split("")).collect(Collectors.summingInt(
                Integer::parseInt
        ));
        System.out.println(sum);
    }
}
