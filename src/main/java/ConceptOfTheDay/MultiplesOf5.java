package ConceptOfTheDay;

import java.util.List;

public class MultiplesOf5 {

    public static void main(String[] args) {
        List<Integer> integers=List.of(1,5,6,10,12);
        integers.stream().filter(i->i%5==0).forEach(System.out::println);
    }
}
