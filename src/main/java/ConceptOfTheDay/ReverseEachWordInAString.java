package ConceptOfTheDay;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseEachWordInAString {

    public static void main(String[] args) {
        String words="hi mean time";

       String newResult= Arrays.stream(words.split(" ")).
               collect(Collectors.collectingAndThen(Collectors.toList()
                       ,list->{
                           Collections.reverse(list);
                   return list.stream(); })).collect(Collectors.joining(" "));

        System.out.println(newResult);

     String result=   Arrays.stream(words.split(" ")).
                map(word->new StringBuffer(word).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(result);
    }
}
