package ConceptOfTheDay;

import java.util.Arrays;
import java.util.OptionalDouble;

public class AverageSumInArray {

    public static void main(String[] args) {
        int [] nums={1,2,2,567,6};
       double aDouble= Arrays.stream(nums).average().getAsDouble();
        System.out.println(aDouble);

        long l=Arrays.stream(nums).sum();
        System.out.println(l+"->l");
    }
}
