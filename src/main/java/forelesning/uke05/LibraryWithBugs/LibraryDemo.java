package forelesning.uke05.LibraryWithBugs;

/**
 * Simple driver to demonstrate the Library API.
 */
public class LibraryDemo {
    /**
     * Runs a simple demo of the library system.
     * @param args command-line args
     */
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new BookCopy("Head First Java"));
        library.addBook(new BookCopy("Design Patterns"));

        System.out.println("Lån ut 'Head First Java': " + library.lendBook("Head First Java", "u1"));
        System.out.println("Lån ut 'Head First Java' igjen: " + library.lendBook("Head First Java", "u2"));

        BookCopy copyToReturn = library.findBookByTitle("Head First Java");
        library.returnBook(copyToReturn);
        System.out.println("Etter retur: " + library.lendBook("Head First Java", "u3"));

        System.out.println("Ukjent tittel: " + library.lendBook("Finnes ikke", "u1"));
        System.out.println("Antall lån totalt: " + library.getNoLendings());
    }
}
