package ConceptOfTheDay;

import java.util.Arrays;
import java.util.stream.IntStream;

public class TwoSortedWithoutDuplicate {

    public static void main(String[] args) {
        int a[]={3,4,2,1,1};
        int b[]={3,5,7,3};

        IntStream.concat(Arrays.stream(a),Arrays.stream(b)).sorted().distinct().forEach(System.out::println);
    }
}
