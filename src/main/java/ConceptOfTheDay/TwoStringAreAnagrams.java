package ConceptOfTheDay;

import java.util.Arrays;
import java.util.stream.Collectors;

public class TwoStringAreAnagrams {

    public static void main(String[] args) {
        String x="Geeks";
        String y="skeeg";

       x= Arrays.stream(x.split("")).map(i->i.toLowerCase()).sorted().collect(Collectors.joining());
       y=Arrays.stream(y.split("")).map(j->j.toLowerCase()).sorted().collect(Collectors.joining());

       if (x.equals(y))
           System.out.println("truee");
       else
           System.out.println("falslse");
    }
}
