package ConceptOfTheDay;

import java.util.List;

public class RemoveDuplicatesFromTheList {

    public static void main(String[] args) {
        List<String> lists=List.of("buvanehs","kumar","kumar");
        lists.stream().distinct().forEach(System.out::println);
    }
}
