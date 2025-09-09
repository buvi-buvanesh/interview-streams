package ConceptOfTheDay;

import java.util.List;
import java.util.stream.Collectors;

public class JoinPrefixSuffixwithDeli {
        public static void main(String[] args) {
            List<String> coll=List.of("buvi","kumar","let");
            //delimeter placed between each element
            System.out.println(coll.stream().collect(Collectors.joining(" ","c","knand")));

            System.out.println(coll.stream().map(res->"hi "+res.concat(" team")).collect(Collectors.toList()));
        }
}
