package ConceptOfTheDay;

import java.util.List;
import java.util.stream.Collectors;

public class OddAndEven {

    public static void main(String[] args) {
        List<Integer> integers=List.of(1,2,3,4,5,6,7);
        System.out.println(integers.stream().collect(Collectors.partitioningBy(i->i%2==1)));

    }
}
