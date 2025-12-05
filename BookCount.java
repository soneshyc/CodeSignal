package CodeSignal;
import java.util.HashMap;
import java.util.ArrayList;
public class BookCount {
    public static void main(String[] args) {
        // Create and initialize an ArrayList 'books' with some duplicated book titles of your choice
        ArrayList<String> books = new ArrayList<>();
        books.add("The Hobbit");
        books.add("The Da Vinci Code");
        books.add("Harry Potter");
        books.add("The Hobbit");
        books.add("Harry Potter");
        books.add("Harry Potter");

        // Create an empty HashMap 'bookCount' to store the count of each book
        HashMap<String, Integer> bookCount = new HashMap<>();
        
        // Loop through each book in the 'books' list and count the occurrences
        for(String book: books){
            bookCount.put(book, bookCount.getOrDefault(book, 0) + 1);
        }

        // Finally, print the 'bookCount' HashMap
        for(String book: bookCount.keySet()) {
            System.out.println(book + ": " + bookCount.get(book));
        }
    }
    
}
