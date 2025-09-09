package ConceptOfTheDay;

import java.util.Comparator;
import java.util.List;

public class SortListInReversed {

    public static void main(String[] args) {
        List<String> list=List.of("buvane","buvi","kumar");
        System.out.println( list.stream().sorted(Comparator.reverseOrder()).toList());
    }
}
