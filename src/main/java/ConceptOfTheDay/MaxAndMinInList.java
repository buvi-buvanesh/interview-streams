package ConceptOfTheDay;

import java.util.Comparator;
import java.util.List;

public class MaxAndMinInList {

    public static void main(String[] args) {
        List<Integer> integers=List.of(1,2,3,4,4,5);

       Integer i= integers.stream().max(Comparator.naturalOrder()).get();

        Integer j= integers.stream().min(Comparator.naturalOrder()).get();

        System.out.println("i->"+i+" j->"+j);

    }
}
