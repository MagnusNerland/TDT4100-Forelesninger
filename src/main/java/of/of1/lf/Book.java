package of.of1.lf;

public class Book {

    String title;
    int numPages;

    Book(int numpages, String title) {
        this.numPages = numpages;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getNumPages() {
        return numPages;
    }

    public void setNumPages(int pages) {
        this.numPages = pages;
    }

    @Override
    public String toString() {
        return title + " (" + numPages + " pages)";
    }

    public static void main(String[] args) {

        Book book = new Book(100, "Big Java");

        System.out.println("The book \"" + book.getTitle() + "\" has " +
        book.getNumPages() + " pages.");

        book.setNumPages(718);
        book.setTitle("Introduction to Algorithms");
        System.out.println("The book \"" + book.getTitle() + "\" has " +
        book.getNumPages() + " pages.");

        System.out.println(book);

    }
}
