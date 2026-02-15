/**
 * En enkel Book-klasse for å demonstrere Iterable-grensesnittet.
 */
public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" av " + author + " (" + year + ")";
    }

    // Så et par metoder som viser litt tidligere pensum. Hvordan kan man
    // vite om to bøker er like? Vel, i dette eksempelet definerer vi to 
    // bøker som 'den samme' hvis de har samme forfatter, tittel og årstall.
    // På denne måten vil to bøker med samme verdier bli definert som 'like'
    // og bok1.equals(bok2) vil returnere true. 

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return year == book.year &&
               title.equals(book.title) &&
               author.equals(book.author);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(title, author, year);
    }
}
