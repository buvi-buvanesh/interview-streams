package ConceptOfTheDay;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoUnsortedIntoSorted {

    public static void main(String[] args) {
          int []arrayA={1,2,78,64};
          int []arrayB={3,4,67,19};

        IntStream.concat(Arrays.stream(arrayA), Arrays.stream(arrayB)).boxed().sorted().forEach(System.out::println);
    }
}
