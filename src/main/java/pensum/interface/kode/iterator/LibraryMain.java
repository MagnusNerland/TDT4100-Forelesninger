import java.util.Iterator;

/**
 * Hovedklasse som demonstrerer bruk av Library med Iterable-grensesnittet.
 * Viser både for-each-løkke og iterator-basert løkke.
 */
public class LibraryMain {

    public static void main(String[] args) {
        // Lag et bibliotek
        Library library = new Library();

        // Legg til noen bøker
        library.addBook(new Book("Sult", "Knut Hamsun", 1890));
        library.addBook(new Book("Hunger", "Knut Hamsun", 1890));
        library.addBook(new Book("Peer Gynt", "Henrik Ibsen", 1867));
        library.addBook(new Book("Brand", "Henrik Ibsen", 1866));

        System.out.println("=== Bibliotek med " + library.getBookCount() + " bøker ===\n");

        // Demonstrere for-each-løkke (takket være Iterable)
        System.out.println("1. For-each-løkke (mulig fordi Library implementerer Iterable):");
        for (Book book : library) {
            System.out.println("   " + book);
        }

        System.out.println();

        // Demonstrere iterator-basert løkke (ekvivalent med for-each)
        System.out.println("2. Iterator-basert løkke (samme resultat):");
        Iterator<Book> iterator = library.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            System.out.println("   " + book);
        }

        System.out.println();

        // Demonstrere andre metoder
        System.out.println("3. Andre operasjoner:");

        // Sjekking av om en bok finnes selv om det er et nytt bok-objekt
        // vi har laget. Da må en bok kunne sammenlikne seg med andre bøker,
        // ved å overstyre equals() og hashSet() fra Object-klassen. Dermed
        // kan man lage to objekter med samme data, og de vil klassifiseres
        // som den samme boken.

        // Sjekk om en bok finnes
        Book sult = new Book("Sult", "Knut Hamsun", 1890);
        System.out.println("   Inneholder 'Sult'? " + library.contains(sult));

        Book brand = new Book("Brand", "Henrik Ibsen", 1866);
        System.out.println("   Fjerner 'Brand'...");
        // Siden equals() og hashSet() er overskrevet kan vi sende inn en 
        // annen bok med de samme verdiene, og listen sin remove vil fjerne
        // den korrekte boken.
        library.removeBook(brand);
        System.out.println("   Antall bøker nå: " + library.getBookCount());

        System.out.println();

        // Vis gjenværende bøker
        System.out.println("4. Gjenværende bøker etter fjerning:");
        for (Book book : library) {
            System.out.println("   " + book);
        }

        // Når du har skjønt lambda (se funksjonelle.md) kan du gjøre dette:
        // En Iterator har en foreach-metode som tar inn noe som 
        // skal gjøres - den skal ikke returnere noe. Perfekt til utskrift:
        System.out.println("\nHvis vi vil bruke lambda:");
        library.forEach(b -> System.out.println("Boken er: "+b));

        // Denne måten kaller enkelt og greit en utskrift av hver bok:
        System.out.println("\nHvis vi vil være kule:");
        library.forEach(System.out::println);
            
    }
}
