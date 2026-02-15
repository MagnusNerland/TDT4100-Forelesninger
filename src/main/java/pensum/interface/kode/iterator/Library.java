import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * Library-klasse som implementerer Iterable<Book>.
 * Dette gjør at vi kan bruke for-each-løkke for å gå gjennom bøkene.
 */
public class Library implements Iterable<Book> {

    private Collection<Book> books = new ArrayList<Book>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    /**
     * Returnerer antall bøker i biblioteket.
     */
    public int getBookCount() {
        return books.size();
    }

    /**
     * Sjekker om biblioteket inneholder en gitt bok.
     */
    public boolean contains(Book book) {
        return books.contains(book);
    }

    /**
     * Fra Iterable<Book>-grensesnittet.
     * Denne metoden gjør at vi kan bruke for-each-løkke med Library.
     */
    @Override
    public Iterator<Book> iterator() {
        return books.iterator();
    }
}
