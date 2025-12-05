package CodeSignal;

import java.util.HashMap;
import java.util.Map;

public class HashMapPractice {
    
    public static void main(String[] args) {
        HashMap<String, String> libraryCatalog = new HashMap<>(Map.of (
            "book1", "The Little Prince",
            "book2", "The Hobbit",
            "book3", "The Catcher in the Rye"
        ));

        System.out.println(libraryCatalog.get("book2"));
    }
}
