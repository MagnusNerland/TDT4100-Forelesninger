package forelesning.uke05.LibraryWithBugs;

/**
 * Public API for the library system.
 * Coordinates book collection and loan register.
 */
public class Library {
    private BookCollection bookCollection;
    private LoanRegister loanRegister;
    private int noLendings;

    public Library() {
        bookCollection = new BookCollection();
        loanRegister = new LoanRegister();
    }

    /**
     * @return total number of successful lendings
     */
    public int getNoLendings() {
        return noLendings;
    }

    /**
     * Adds a copy to the library.
     * @param book copy to add
     */
    public void addBook(BookCopy book) {
        if (book == null) {
            throw new IllegalArgumentException();
        }
        bookCollection.addBook(book);
    }

    /**
     * Finds a copy by title.
     * @param title book title
     * @return matching copy or null
     */
    public BookCopy findBookByTitle(String title) {
        return bookCollection.findBookByTitle(title);
    }

    /**
     * Attempts to lend a copy by title.
     * @param title book title
     * @param userId borrower id
     * @return status string
     */
    public String lendBook(String title, String userId) {
        BookCopy book = bookCollection.findBookByTitle(title);
        if (book != null) {
            boolean ok = loanRegister.lend(book, userId);
            if (ok) {
                noLendings++;
                return "CheckedOut";
            }
            return "NotAvailable";
        }
        return "Boken finnes ikke i biblioteket.";
    }

    /**
     * Accepts a returned copy.
     * @param book copy to return
     */
    public void returnBook(BookCopy book) {
        loanRegister.acceptReturn(book);
    }
}
