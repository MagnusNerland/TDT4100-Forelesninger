package forelesning.uke05.LibraryWithBugs;

import java.util.HashMap;

/**
 * Internal collection of book copies, keyed by title.
 */
public class BookCollection {
    // private ArrayList<BookCopy> books;
    private HashMap<String, BookCopy> books;

    public BookCollection() {
        // books = new ArrayList<>();
        books = new HashMap<>();
    }

    /**
     * Adds a copy to the collection.
     * @param book copy to add
     */
    public void addBook(BookCopy book) {
        // books.add(book);
        books.put(book.toString(), book);
    }

    /**
     * Finds a copy by its title.
     * @param title book title
     * @return matching copy or null if not found
     */
    public BookCopy findBookByTitle(String title) {
        return books.get(title);
    }
}
