package ConceptOfTheDay;

import java.util.stream.IntStream;

public class Palindrome {

    public static void main(String[] args) {
        String x="malayalam";
        System.out.println(IntStream.range(0,x.length()/2)
                .allMatch(i->x.charAt(i)==x.charAt(x.length()-1-i)));
    }
}
