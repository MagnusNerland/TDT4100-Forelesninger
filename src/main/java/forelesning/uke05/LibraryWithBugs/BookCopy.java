package forelesning.uke05.LibraryWithBugs;

/**
 * Represents a physical copy of a book in the library.
 * A copy can be available or checked out to a borrower.
 */
public class BookCopy {
    private String title;
    // private boolean available;
    private String borrowerId;

    public BookCopy(String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null");
        }
        this.title = title;
        // available = true;
    }

    /**
     * @return title of this book copy
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return true if the copy is not currently checked out
     */
    public boolean isAvailable() {
        // return available;
        return borrowerId == null;
    }

    /**
     * Attempts to lend this copy to a borrower.
     * @param userId borrower identifier
     * @return status string
     */
    public String lendBook(String userId) {
        if (!isAvailable()) {
            return "NotAvailable";
        }
        // available = false;
        borrowerId = userId;
        return "CheckedOut";
    }

    /**
     * Returns this copy to the library.
     */
    public void returnBook() {
        // available = true;
        borrowerId = null;
    }

    @Override
    public String toString() {
        return title;
    }
}
