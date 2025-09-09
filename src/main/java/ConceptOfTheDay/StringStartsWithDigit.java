package ConceptOfTheDay;

import java.util.List;
import java.util.stream.Collectors;

public class StringStartsWithDigit {

    public static void main(String[] args) {
        List<String>strings=List.of("1buv","kumar","3klelr","je2");

        List<String> result= strings.stream().filter(word->(Character.isDigit(word.charAt(0))))
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
