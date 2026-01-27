package forelesning.uke05.LibraryWithBugs;

import java.util.HashMap;
import java.util.Map;

/**
 * Internal register that tracks which copies are loaned out.
 */
public class LoanRegister {
    private Map<BookCopy, String> loans = new HashMap<>();

    /**
     * Tries to lend a copy to a borrower and records the loan.
     * @param copy book copy
     * @param borrowerId borrower id
     * @return true if lending succeeded
     */
    public boolean lend(BookCopy copy, String borrowerId) {
        if (copy == null || borrowerId == null) {
            return false;
        }
        if (!copy.isAvailable()) {
            return false;
        }
        String status = copy.lendBook(borrowerId);
        if ("CheckedOut".equals(status)) {
            loans.put(copy, borrowerId);
            return true;
        }
        return false;
    }

    /**
     * Accepts a returned copy and removes it from the register.
     * @param copy book copy
     */
    public void acceptReturn(BookCopy copy) {
        if (copy == null) {
            return;
        }
        copy.returnBook();
        loans.remove(copy);
    }
}
