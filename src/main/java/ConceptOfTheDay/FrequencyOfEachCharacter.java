package ConceptOfTheDay;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FrequencyOfEachCharacter {

    public static void main(String[] args) {
        String str="kumarkumar";

    Map<Character, Long> results= str.chars().mapToObj(ch->(char)ch).collect(Collectors.groupingBy(i->i,Collectors.counting()));

    results.entrySet().stream().forEach(System.out::println);

      Map<Character,Long>result= str.chars().mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity()
                        ,Collectors.counting()));
        System.out.println(result);
    }
}
