package ConceptOfTheDay;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequnecyOfEachElementInArray {

    public static void main(String[] args) {
        int a[]={1,2,3,4,5,5,6,6};
      Map<Integer,Long> result=Arrays.stream(a).boxed().collect(Collectors.groupingBy(
                Function.identity(),Collectors.counting()
        ));
        System.out.println(result);
    }
}
