package ConceptOfTheDay;

import java.util.Arrays;

public class LastElementOfAnArray {

    public static void main(String[] args) {
        int a[]={1,2,3,4,4,6};
        int number=Arrays.stream(a).skip(a.length-1).findFirst().getAsInt();
        System.out.println(number);
    }
}
