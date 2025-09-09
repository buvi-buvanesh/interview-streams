package ConceptOfTheDay;

import java.util.Comparator;
import java.util.List;

public class SecondLargestInList {

    public static void main(String[] args) {
        List<Integer>integers=List.of(1,2,3,4,45,6);

        var result=integers.stream().sorted().skip(integers.size()-2).findFirst().get();
        System.out.println(result);

        System.out.println("second element "+ integers.stream()
                        .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get());
    }
}
